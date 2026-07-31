package com.example.data.verification

import com.example.model.Verification
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest

interface VerificationService {
    suspend fun getVerificationStatus(userId: String): Result<Verification>
    suspend fun submitVerification(verification: Verification): Result<Unit>
}

class SupabaseVerificationService(private val supabaseClient: SupabaseClient) : VerificationService {
    override suspend fun getVerificationStatus(userId: String): Result<Verification> {
        return try {
            val v = supabaseClient.postgrest["verifications"]
                .select { filter { eq("user_id", userId) } }
                .decodeSingle<Verification>()
            Result.success(v)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun submitVerification(verification: Verification): Result<Unit> {
        return try {
            supabaseClient.postgrest["verifications"].upsert(verification)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
