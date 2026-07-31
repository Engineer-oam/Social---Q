package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.model.messaging.Message
import com.example.model.messaging.MessageStatus

@Entity(tableName = "messages")
data class MessageEntity(
    @PrimaryKey val id: String,
    val conversationId: String,
    val senderId: String,
    val text: String,
    val mediaUrl: String?,
    val mediaType: String?,
    val voiceNoteUrl: String?,
    val voiceNoteDurationMs: Long,
    val timestamp: Long,
    val status: String,
    val isPinned: Boolean,
    val replyToMessageId: String?
)

fun MessageEntity.toDomainModel() = Message(
    id = id,
    conversationId = conversationId,
    senderId = senderId,
    text = text,
    mediaUrl = mediaUrl,
    mediaType = mediaType,
    voiceNoteUrl = voiceNoteUrl,
    voiceNoteDurationMs = voiceNoteDurationMs,
    timestamp = timestamp,
    status = MessageStatus.valueOf(status),
    isPinned = isPinned,
    replyToMessageId = replyToMessageId
)

fun Message.toEntity() = MessageEntity(
    id = id,
    conversationId = conversationId,
    senderId = senderId,
    text = text,
    mediaUrl = mediaUrl,
    mediaType = mediaType,
    voiceNoteUrl = voiceNoteUrl,
    voiceNoteDurationMs = voiceNoteDurationMs,
    timestamp = timestamp,
    status = status.name,
    isPinned = isPinned,
    replyToMessageId = replyToMessageId
)
