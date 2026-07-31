package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.model.messaging.CallHistory
import com.example.model.messaging.CallType

@Entity(tableName = "call_history")
data class CallHistoryEntity(
    @PrimaryKey val id: String,
    val callerId: String,
    val receiverId: String,
    val type: String,
    val timestamp: Long,
    val durationMs: Long,
    val isMissed: Boolean
)

fun CallHistoryEntity.toDomainModel() = CallHistory(
    id = id,
    callerId = callerId,
    receiverId = receiverId,
    type = CallType.valueOf(type),
    timestamp = timestamp,
    durationMs = durationMs,
    isMissed = isMissed
)

fun CallHistory.toEntity() = CallHistoryEntity(
    id = id,
    callerId = callerId,
    receiverId = receiverId,
    type = type.name,
    timestamp = timestamp,
    durationMs = durationMs,
    isMissed = isMissed
)
