package com.example.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Post(
    @SerialName("id") val id: String,
    @SerialName("author_id") val authorId: String,
    @SerialName("content") val content: String,
    @SerialName("media_urls") val mediaUrls: List<String> = emptyList(),
    @SerialName("likes_count") val likesCount: Int = 0,
    @SerialName("comments_count") val commentsCount: Int = 0,
    @SerialName("created_at") val createdAt: String = "",
    @SerialName("author_name") val authorName: String = "",
    @SerialName("author_username") val authorUsername: String = "",
    @SerialName("author_avatar_url") val authorAvatarUrl: String = "",
    @SerialName("is_liked_by_me") val isLikedByMe: Boolean = false,
    @SerialName("is_bookmarked") val isBookmarked: Boolean = false
)
