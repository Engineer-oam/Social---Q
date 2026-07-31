package com.example.model.notification

import kotlinx.serialization.Serializable

@Serializable
data class Notification(
    val id: String,
    val type: NotificationType,
    val senderId: String,
    val senderName: String,
    val senderAvatarUrl: String?,
    val targetId: String?, // ID of the post/comment/conversation related to the notification
    val content: String, // E.g. "liked your photo", "Started following you"
    val timestamp: Long,
    val isRead: Boolean = false,
    val groupKey: String? = null,
    val metadata: Map<String, String> = emptyMap()
)

enum class NotificationType {
    LIKE,
    COMMENT,
    REPLY,
    MENTION,
    FOLLOW,
    FOLLOW_REQUEST,
    ACCEPTED_REQUEST,
    MESSAGE,
    MESSAGE_REQUEST,
    VOICE_CALL,
    VIDEO_CALL,
    MISSED_CALL,
    STORY_REPLY,
    STORY_REACTION,
    REEL_INTERACTION,
    BOOKMARK,
    PROFILE_VERIFICATION,
    BUSINESS_VERIFICATION,
    PROFESSIONAL_UPDATE,
    SYSTEM_ANNOUNCEMENT,
    SECURITY_ALERT,
    LOGIN_ALERT,
    PASSWORD_CHANGE
}

@Serializable
data class NotificationPreferences(
    val messagesEnabled: Boolean = true,
    val callsEnabled: Boolean = true,
    val likesEnabled: Boolean = true,
    val commentsEnabled: Boolean = true,
    val mentionsEnabled: Boolean = true,
    val followsEnabled: Boolean = true,
    val storiesEnabled: Boolean = true,
    val reelsEnabled: Boolean = true,
    val professionalEnabled: Boolean = true,
    val businessEnabled: Boolean = true,
    val securityEnabled: Boolean = true,
    val marketingEnabled: Boolean = false,
    val systemEnabled: Boolean = true,
    val quietHoursEnabled: Boolean = false,
    val quietHoursStart: String = "22:00", // HH:mm
    val quietHoursEnd: String = "07:00",
    val doNotDisturbEnabled: Boolean = false
)
