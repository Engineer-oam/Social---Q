package com.example.data.profile

import com.example.model.Profile
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest

class SupabaseProfileService(private val supabaseClient: SupabaseClient) : ProfileService {

    override suspend fun getProfile(userId: String): Result<Profile> {
        return try {
            val profile = supabaseClient.postgrest["profiles"]
                .select { filter { eq("id", userId) } }
                .decodeSingle<Profile>()
            Result.success(profile)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateProfile(profile: Profile): Result<Unit> {
        return try {
            supabaseClient.postgrest["profiles"]
                .upsert(profile)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
