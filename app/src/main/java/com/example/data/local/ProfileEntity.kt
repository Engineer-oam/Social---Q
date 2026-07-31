package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.model.Profile

@Entity(tableName = "profiles")
data class ProfileEntity(
    @PrimaryKey val id: String,
    val username: String,
    val displayName: String,
    val bio: String,
    val website: String,
    val location: String,
    val occupation: String,
    val company: String,
    val profilePhotoUrl: String,
    val coverPhotoUrl: String,
    val isVerified: Boolean,
    val isProfessional: Boolean,
    val isBusiness: Boolean,
    val followersCount: Int,
    val followingCount: Int,
    val postsCount: Int
)

fun ProfileEntity.toDomainModel() = Profile(
    id = id,
    username = username,
    displayName = displayName,
    bio = bio,
    website = website,
    location = location,
    occupation = occupation,
    company = company,
    profilePhotoUrl = profilePhotoUrl,
    coverPhotoUrl = coverPhotoUrl,
    isVerified = isVerified,
    isProfessional = isProfessional,
    isBusiness = isBusiness,
    followersCount = followersCount,
    followingCount = followingCount,
    postsCount = postsCount
)

fun Profile.toEntity() = ProfileEntity(
    id = id,
    username = username,
    displayName = displayName,
    bio = bio,
    website = website,
    location = location,
    occupation = occupation,
    company = company,
    profilePhotoUrl = profilePhotoUrl,
    coverPhotoUrl = coverPhotoUrl,
    isVerified = isVerified,
    isProfessional = isProfessional,
    isBusiness = isBusiness,
    followersCount = followersCount,
    followingCount = followingCount,
    postsCount = postsCount
)
