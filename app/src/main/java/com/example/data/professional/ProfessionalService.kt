package com.example.data.professional

import com.example.model.ProfessionalProfile
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest

interface ProfessionalService {
    suspend fun getProfessionalProfile(userId: String): Result<ProfessionalProfile>
    suspend fun updateProfessionalProfile(profile: ProfessionalProfile): Result<Unit>
}

class SupabaseProfessionalService(private val supabaseClient: SupabaseClient) : ProfessionalService {
    override suspend fun getProfessionalProfile(userId: String): Result<ProfessionalProfile> {
        return try {
            val profile = supabaseClient.postgrest["professional_profiles"]
                .select { filter { eq("user_id", userId) } }
                .decodeSingle<ProfessionalProfile>()
            Result.success(profile)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateProfessionalProfile(profile: ProfessionalProfile): Result<Unit> {
        return try {
            supabaseClient.postgrest["professional_profiles"].upsert(profile)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
