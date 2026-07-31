package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.model.messaging.Conversation

@Entity(tableName = "conversations")
data class ConversationEntity(
    @PrimaryKey val id: String,
    val isGroup: Boolean,
    val participants: String, // comma separated for simplicity in this demo
    val groupName: String?,
    val groupAvatarUrl: String?,
    val unreadCount: Int,
    val isPinned: Boolean,
    val isMuted: Boolean,
    val isArchived: Boolean,
    val isRequest: Boolean
)

fun ConversationEntity.toDomainModel() = Conversation(
    id = id,
    isGroup = isGroup,
    participants = participants.split(",").filter { it.isNotBlank() },
    groupName = groupName,
    groupAvatarUrl = groupAvatarUrl,
    unreadCount = unreadCount,
    isPinned = isPinned,
    isMuted = isMuted,
    isArchived = isArchived,
    isRequest = isRequest
)

fun Conversation.toEntity() = ConversationEntity(
    id = id,
    isGroup = isGroup,
    participants = participants.joinToString(","),
    groupName = groupName,
    groupAvatarUrl = groupAvatarUrl,
    unreadCount = unreadCount,
    isPinned = isPinned,
    isMuted = isMuted,
    isArchived = isArchived,
    isRequest = isRequest
)
