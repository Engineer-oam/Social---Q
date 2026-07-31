package com.example.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Reel(
    @SerialName("id") val id: String,
    @SerialName("author_id") val authorId: String,
    @SerialName("video_url") val videoUrl: String,
    @SerialName("caption") val caption: String = "",
    @SerialName("likes_count") val likesCount: Int = 0,
    @SerialName("comments_count") val commentsCount: Int = 0,
    @SerialName("created_at") val createdAt: String = "",
    @SerialName("author_name") val authorName: String = "",
    @SerialName("author_username") val authorUsername: String = "",
    @SerialName("author_avatar_url") val authorAvatarUrl: String = "",
    @SerialName("is_liked_by_me") val isLikedByMe: Boolean = false,
    @SerialName("is_bookmarked") val isBookmarked: Boolean = false
)
