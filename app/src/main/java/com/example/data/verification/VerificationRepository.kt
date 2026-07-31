package com.example.data.verification

import com.example.model.Verification

interface VerificationRepository {
    suspend fun getVerificationStatus(userId: String): Result<Verification>
    suspend fun submitVerification(verification: Verification): Result<Unit>
}

class VerificationRepositoryImpl(private val verificationService: VerificationService) : VerificationRepository {
    override suspend fun getVerificationStatus(userId: String): Result<Verification> {
        return verificationService.getVerificationStatus(userId)
    }

    override suspend fun submitVerification(verification: Verification): Result<Unit> {
        return verificationService.submitVerification(verification)
    }
}
