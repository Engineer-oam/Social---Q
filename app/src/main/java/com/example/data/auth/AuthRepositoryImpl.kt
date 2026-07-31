package com.example.data.auth

class AuthRepositoryImpl(private val authService: AuthService) : AuthRepository {
    override suspend fun signIn(email: String, pass: String): Result<Unit> {
        return authService.signIn(email, pass)
    }

    override suspend fun signUp(email: String, pass: String): Result<Unit> {
        return authService.signUp(email, pass)
    }

    override suspend fun resetPassword(email: String): Result<Unit> {
        return authService.resetPassword(email)
    }

    override suspend fun signOut(): Result<Unit> {
        return authService.signOut()
    }

    override suspend fun restoreSession(): Result<Boolean> {
        return Result.success(false) // TODO: Check actual session
    }

    override suspend fun completeOnboarding(): Result<Unit> {
        return Result.success(Unit) // TODO: Update onboarding status
    }

    override fun getCurrentUserId(): String? {
        return authService.getCurrentUserId()
    }
}
