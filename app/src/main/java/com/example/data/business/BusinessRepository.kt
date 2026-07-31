package com.example.data.business

import com.example.model.BusinessProfile

interface BusinessRepository {
    suspend fun getBusinessProfile(userId: String): Result<BusinessProfile>
    suspend fun updateBusinessProfile(profile: BusinessProfile): Result<Unit>
}

class BusinessRepositoryImpl(private val businessService: BusinessService) : BusinessRepository {
    override suspend fun getBusinessProfile(userId: String): Result<BusinessProfile> {
        return businessService.getBusinessProfile(userId)
    }

    override suspend fun updateBusinessProfile(profile: BusinessProfile): Result<Unit> {
        return businessService.updateBusinessProfile(profile)
    }
}
