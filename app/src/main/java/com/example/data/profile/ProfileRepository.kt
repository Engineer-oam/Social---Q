package com.example.data.profile

import com.example.model.Profile
import kotlinx.coroutines.flow.Flow

interface ProfileRepository {
    fun getProfileFlow(userId: String): Flow<Profile?>
    suspend fun fetchProfile(userId: String): Result<Profile>
    suspend fun updateProfile(profile: Profile): Result<Unit>
}
