package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.model.Reel

@Entity(tableName = "reels")
data class ReelEntity(
    @PrimaryKey val id: String,
    val authorId: String,
    val videoUrl: String,
    val caption: String,
    val likesCount: Int,
    val commentsCount: Int,
    val createdAt: String,
    val authorName: String,
    val authorUsername: String,
    val authorAvatarUrl: String,
    val isLikedByMe: Boolean,
    val isBookmarked: Boolean
)

fun ReelEntity.toDomainModel(): Reel {
    return Reel(
        id = id,
        authorId = authorId,
        videoUrl = videoUrl,
        caption = caption,
        likesCount = likesCount,
        commentsCount = commentsCount,
        createdAt = createdAt,
        authorName = authorName,
        authorUsername = authorUsername,
        authorAvatarUrl = authorAvatarUrl,
        isLikedByMe = isLikedByMe,
        isBookmarked = isBookmarked
    )
}

fun Reel.toEntity(): ReelEntity {
    return ReelEntity(
        id = id,
        authorId = authorId,
        videoUrl = videoUrl,
        caption = caption,
        likesCount = likesCount,
        commentsCount = commentsCount,
        createdAt = createdAt,
        authorName = authorName,
        authorUsername = authorUsername,
        authorAvatarUrl = authorAvatarUrl,
        isLikedByMe = isLikedByMe,
        isBookmarked = isBookmarked
    )
}
