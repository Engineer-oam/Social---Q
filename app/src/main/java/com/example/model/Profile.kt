package com.example.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Profile(
    @SerialName("id") val id: String,
    @SerialName("username") val username: String,
    @SerialName("display_name") val displayName: String,
    @SerialName("bio") val bio: String = "",
    @SerialName("website") val website: String = "",
    @SerialName("location") val location: String = "",
    @SerialName("occupation") val occupation: String = "",
    @SerialName("company") val company: String = "",
    @SerialName("profile_photo_url") val profilePhotoUrl: String = "",
    @SerialName("cover_photo_url") val coverPhotoUrl: String = "",
    @SerialName("is_verified") val isVerified: Boolean = false,
    @SerialName("is_professional") val isProfessional: Boolean = false,
    @SerialName("is_business") val isBusiness: Boolean = false,
    @SerialName("followers_count") val followersCount: Int = 0,
    @SerialName("following_count") val followingCount: Int = 0,
    @SerialName("posts_count") val postsCount: Int = 0
)
