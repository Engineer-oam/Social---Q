package com.example.data.auth

/**
 * Interface defining the Authentication Service.
 * In a real implementation with Supabase or Firebase, this would handle network calls.
 */
interface AuthService {
    suspend fun signIn(email: String, pass: String): Result<Unit>
    suspend fun signUp(email: String, pass: String): Result<Unit>
    suspend fun resetPassword(email: String): Result<Unit>
    suspend fun signOut(): Result<Unit>
    fun getCurrentUserId(): String?
}

/**
 * Interface defining the Authentication Repository.
 * This is responsible for coordinating the AuthService and local data caching (e.g. Session).
 */
interface AuthRepository {
    suspend fun signIn(email: String, pass: String): Result<Unit>
    suspend fun signUp(email: String, pass: String): Result<Unit>
    suspend fun resetPassword(email: String): Result<Unit>
    suspend fun signOut(): Result<Unit>
    
    // Checks if there's a valid stored session
    suspend fun restoreSession(): Result<Boolean>
    
    fun getCurrentUserId(): String?
    
    // Updates onboarding progress
    suspend fun completeOnboarding(): Result<Unit>
}
