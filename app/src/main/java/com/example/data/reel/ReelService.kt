package com.example.data.reel

import com.example.model.Reel
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest

interface ReelService {
    suspend fun getReels(userId: String): Result<List<Reel>>
    suspend fun createReel(reel: Reel): Result<Unit>
    suspend fun likeReel(reelId: String, userId: String): Result<Unit>
    suspend fun unlikeReel(reelId: String, userId: String): Result<Unit>
}

class SupabaseReelService(private val supabaseClient: SupabaseClient) : ReelService {
    override suspend fun getReels(userId: String): Result<List<Reel>> {
        return try {
            val reels = supabaseClient.postgrest["reels"]
                .select { 
                    order("created_at", io.github.jan.supabase.postgrest.query.Order.DESCENDING)
                    limit(20)
                }
                .decodeList<Reel>()
            Result.success(reels)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun createReel(reel: Reel): Result<Unit> {
        return try {
            supabaseClient.postgrest["reels"].insert(reel)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun likeReel(reelId: String, userId: String): Result<Unit> {
        return try {
            val data = mapOf("reel_id" to reelId, "user_id" to userId)
            supabaseClient.postgrest["reel_likes"].insert(data)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun unlikeReel(reelId: String, userId: String): Result<Unit> {
        return try {
            supabaseClient.postgrest["reel_likes"].delete {
                filter {
                    eq("reel_id", reelId)
                    eq("user_id", userId)
                }
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
