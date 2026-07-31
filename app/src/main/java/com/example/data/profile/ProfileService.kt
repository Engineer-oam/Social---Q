package com.example.data.profile

import com.example.model.Profile

interface ProfileService {
    suspend fun getProfile(userId: String): Result<Profile>
    suspend fun updateProfile(profile: Profile): Result<Unit>
}
