package com.example.data.notification

import com.example.model.notification.Notification
import com.example.model.notification.NotificationType
import kotlinx.coroutines.delay
import java.util.UUID

class NotificationServiceImpl {

    suspend fun fetchNotifications(): Result<List<Notification>> {
        delay(500)
        // Provide some initial notifications
        val notifications = listOf(
            Notification(
                id = UUID.randomUUID().toString(),
                type = NotificationType.LIKE,
                senderId = "user1",
                senderName = "Alice Doe",
                senderAvatarUrl = "https://i.pravatar.cc/150?u=alice",
                targetId = "post1",
                content = "liked your photo",
                timestamp = System.currentTimeMillis() - 1000 * 60 * 5,
                isRead = false
            ),
            Notification(
                id = UUID.randomUUID().toString(),
                type = NotificationType.COMMENT,
                senderId = "user2",
                senderName = "Bob Smith",
                senderAvatarUrl = "https://i.pravatar.cc/150?u=bob",
                targetId = "post1",
                content = "commented: Great shot!",
                timestamp = System.currentTimeMillis() - 1000 * 60 * 60,
                isRead = true
            ),
            Notification(
                id = UUID.randomUUID().toString(),
                type = NotificationType.FOLLOW,
                senderId = "user3",
                senderName = "Charlie",
                senderAvatarUrl = "https://i.pravatar.cc/150?u=charlie",
                targetId = null,
                content = "started following you",
                timestamp = System.currentTimeMillis() - 1000 * 60 * 60 * 24,
                isRead = false
            ),
            Notification(
                id = UUID.randomUUID().toString(),
                type = NotificationType.SECURITY_ALERT,
                senderId = "system",
                senderName = "Security",
                senderAvatarUrl = null,
                targetId = null,
                content = "New login from an unrecognized device",
                timestamp = System.currentTimeMillis() - 1000 * 60 * 60 * 48,
                isRead = false
            )
        )
        return Result.success(notifications)
    }

    suspend fun muteSimilar(id: String): Result<Unit> {
        delay(300)
        return Result.success(Unit)
    }
}
