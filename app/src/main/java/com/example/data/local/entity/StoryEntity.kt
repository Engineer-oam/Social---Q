package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.model.Story

@Entity(tableName = "stories")
data class StoryEntity(
    @PrimaryKey val id: String,
    val authorId: String,
    val mediaUrl: String,
    val isVideo: Boolean,
    val createdAt: String,
    val expiresAt: String,
    val authorName: String,
    val authorAvatarUrl: String,
    val viewed: Boolean
)

fun StoryEntity.toDomainModel(): Story {
    return Story(
        id = id,
        authorId = authorId,
        mediaUrl = mediaUrl,
        isVideo = isVideo,
        createdAt = createdAt,
        expiresAt = expiresAt,
        authorName = authorName,
        authorAvatarUrl = authorAvatarUrl,
        viewed = viewed
    )
}

fun Story.toEntity(): StoryEntity {
    return StoryEntity(
        id = id,
        authorId = authorId,
        mediaUrl = mediaUrl,
        isVideo = isVideo,
        createdAt = createdAt,
        expiresAt = expiresAt,
        authorName = authorName,
        authorAvatarUrl = authorAvatarUrl,
        viewed = viewed
    )
}
