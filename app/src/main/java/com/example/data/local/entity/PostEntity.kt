package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.model.Post
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@Entity(tableName = "posts")
data class PostEntity(
    @PrimaryKey val id: String,
    val authorId: String,
    val content: String,
    val mediaUrlsJson: String,
    val likesCount: Int,
    val commentsCount: Int,
    val createdAt: String,
    val authorName: String,
    val authorUsername: String,
    val authorAvatarUrl: String,
    val isLikedByMe: Boolean,
    val isBookmarked: Boolean
)

fun PostEntity.toDomainModel(): Post {
    return Post(
        id = id,
        authorId = authorId,
        content = content,
        mediaUrls = try { Json.decodeFromString<List<String>>(mediaUrlsJson) } catch (e: Exception) { emptyList() },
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

fun Post.toEntity(): PostEntity {
    return PostEntity(
        id = id,
        authorId = authorId,
        content = content,
        mediaUrlsJson = Json.encodeToString(mediaUrls),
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
