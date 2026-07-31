package com.example.data.follower

import com.example.model.Profile
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest

class SupabaseFollowerService(private val supabaseClient: SupabaseClient) : FollowerService {

    // Note: In a real Supabase DB, you'd likely have a RPC call or a join to fetch profiles based on follower mappings.
    // For now we'll simulate this with postgrest to keep it simple, or return empty list.
    
    override suspend fun getFollowers(userId: String): Result<List<Profile>> {
        return try {
            // Simulated: assuming a view `followers_view` exists
            // val profiles = supabaseClient.postgrest["followers_view"].select { filter { eq("following_id", userId) } }.decodeList<Profile>()
            Result.success(emptyList()) // Placeholder
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getFollowing(userId: String): Result<List<Profile>> {
        return try {
            Result.success(emptyList()) // Placeholder
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun followUser(followerId: String, followingId: String): Result<Unit> {
        return try {
            val data = mapOf(
                "follower_id" to followerId,
                "following_id" to followingId
            )
            supabaseClient.postgrest["followers"].insert(data)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun unfollowUser(followerId: String, followingId: String): Result<Unit> {
        return try {
            supabaseClient.postgrest["followers"].delete {
                filter {
                    eq("follower_id", followerId)
                    eq("following_id", followingId)
                }
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun checkFollowStatus(followerId: String, followingId: String): Result<Boolean> {
        return try {
            val count = supabaseClient.postgrest["followers"].select {
                filter {
                    eq("follower_id", followerId)
                    eq("following_id", followingId)
                }
            }.data.length // fallback or proper usage
            
            Result.success(false) 
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
