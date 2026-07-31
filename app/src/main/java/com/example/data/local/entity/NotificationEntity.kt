package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.model.notification.Notification
import com.example.model.notification.NotificationType
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@Entity(tableName = "notifications")
data class NotificationEntity(
    @PrimaryKey val id: String,
    val type: String,
    val senderId: String,
    val senderName: String,
    val senderAvatarUrl: String?,
    val targetId: String?,
    val content: String,
    val timestamp: Long,
    val isRead: Boolean,
    val groupKey: String?,
    val metadataJson: String
)

fun NotificationEntity.toDomainModel(): Notification {
    val meta = try {
        Json.decodeFromString<Map<String, String>>(metadataJson)
    } catch (e: Exception) {
        emptyMap()
    }
    return Notification(
        id = id,
        type = NotificationType.valueOf(type),
        senderId = senderId,
        senderName = senderName,
        senderAvatarUrl = senderAvatarUrl,
        targetId = targetId,
        content = content,
        timestamp = timestamp,
        isRead = isRead,
        groupKey = groupKey,
        metadata = meta
    )
}

fun Notification.toEntity(): NotificationEntity {
    return NotificationEntity(
        id = id,
        type = type.name,
        senderId = senderId,
        senderName = senderName,
        senderAvatarUrl = senderAvatarUrl,
        targetId = targetId,
        content = content,
        timestamp = timestamp,
        isRead = isRead,
        groupKey = groupKey,
        metadataJson = Json.encodeToString(metadata)
    )
}
