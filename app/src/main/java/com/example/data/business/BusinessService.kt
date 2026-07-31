package com.example.data.business

import com.example.model.BusinessProfile
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest

interface BusinessService {
    suspend fun getBusinessProfile(userId: String): Result<BusinessProfile>
    suspend fun updateBusinessProfile(profile: BusinessProfile): Result<Unit>
}

class SupabaseBusinessService(private val supabaseClient: SupabaseClient) : BusinessService {
    override suspend fun getBusinessProfile(userId: String): Result<BusinessProfile> {
        return try {
            val profile = supabaseClient.postgrest["business_profiles"]
                .select { filter { eq("user_id", userId) } }
                .decodeSingle<BusinessProfile>()
            Result.success(profile)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateBusinessProfile(profile: BusinessProfile): Result<Unit> {
        return try {
            supabaseClient.postgrest["business_profiles"].upsert(profile)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
