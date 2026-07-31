package com.example.model.messaging

import kotlinx.serialization.Serializable

@Serializable
data class Message(
    val id: String,
    val conversationId: String,
    val senderId: String,
    val text: String = "",
    val mediaUrl: String? = null,
    val mediaType: String? = null,
    val voiceNoteUrl: String? = null,
    val voiceNoteDurationMs: Long = 0,
    val timestamp: Long,
    val status: MessageStatus = MessageStatus.SENT,
    val isPinned: Boolean = false,
    val replyToMessageId: String? = null,
    val reactions: Map<String, String> = emptyMap() // userId -> emoji
)

enum class MessageStatus {
    SENDING, SENT, DELIVERED, READ, FAILED
}

@Serializable
data class Conversation(
    val id: String,
    val isGroup: Boolean,
    val participants: List<String>,
    val groupName: String? = null,
    val groupAvatarUrl: String? = null,
    val lastMessage: Message? = null,
    val unreadCount: Int = 0,
    val isPinned: Boolean = false,
    val isMuted: Boolean = false,
    val isArchived: Boolean = false,
    val isRequest: Boolean = false
)

@Serializable
data class CallHistory(
    val id: String,
    val callerId: String,
    val receiverId: String,
    val type: CallType,
    val timestamp: Long,
    val durationMs: Long = 0,
    val isMissed: Boolean = false
)

enum class CallType {
    VOICE, VIDEO
}
