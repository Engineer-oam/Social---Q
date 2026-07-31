package com.example.data.profile

import com.example.data.local.ProfileDao
import com.example.data.local.toDomainModel
import com.example.data.local.toEntity
import com.example.model.Profile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ProfileRepositoryImpl(
    private val profileService: ProfileService,
    private val profileDao: ProfileDao
) : ProfileRepository {

    override fun getProfileFlow(userId: String): Flow<Profile?> {
        return profileDao.getProfileFlow(userId).map { it?.toDomainModel() }
    }

    override suspend fun fetchProfile(userId: String): Result<Profile> {
        return try {
            val result = profileService.getProfile(userId)
            if (result.isSuccess) {
                val profile = result.getOrNull()
                if (profile != null) {
                    profileDao.insertProfile(profile.toEntity())
                }
            }
            result
        } catch (e: Exception) {
            // Fallback to local cache if network fails
            val cachedProfile = profileDao.getProfile(userId)?.toDomainModel()
            if (cachedProfile != null) {
                Result.success(cachedProfile)
            } else {
                Result.failure(e)
            }
        }
    }

    override suspend fun updateProfile(profile: Profile): Result<Unit> {
        return try {
            // Optimistic update
            profileDao.insertProfile(profile.toEntity())
            val result = profileService.updateProfile(profile)
            if (result.isFailure) {
                // Should potentially rollback here, but keeping it simple for now
                // or refetch the original from remote
            }
            result
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
