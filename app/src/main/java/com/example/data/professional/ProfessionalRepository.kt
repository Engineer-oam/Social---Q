package com.example.data.professional

import com.example.model.ProfessionalProfile

interface ProfessionalRepository {
    suspend fun getProfessionalProfile(userId: String): Result<ProfessionalProfile>
    suspend fun updateProfessionalProfile(profile: ProfessionalProfile): Result<Unit>
}

class ProfessionalRepositoryImpl(
    private val professionalService: ProfessionalService
) : ProfessionalRepository {

    override suspend fun getProfessionalProfile(userId: String): Result<ProfessionalProfile> {
        return professionalService.getProfessionalProfile(userId)
    }

    override suspend fun updateProfessionalProfile(profile: ProfessionalProfile): Result<Unit> {
        return professionalService.updateProfessionalProfile(profile)
    }
}
