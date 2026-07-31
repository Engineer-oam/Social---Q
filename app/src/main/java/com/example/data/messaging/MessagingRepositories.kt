package com.example.data.messaging

import com.example.model.messaging.Conversation
import com.example.model.messaging.Message
import com.example.model.messaging.CallHistory
import kotlinx.coroutines.flow.Flow

interface ConversationRepository {
    fun getActiveConversations(): Flow<List<Conversation>>
    fun getMessageRequests(): Flow<List<Conversation>>
    fun getArchivedConversations(): Flow<List<Conversation>>
    fun getConversation(id: String): Flow<Conversation?>
    suspend fun fetchConversations()
    suspend fun archiveConversation(id: String, archive: Boolean)
    suspend fun pinConversation(id: String, pin: Boolean)
    suspend fun muteConversation(id: String, mute: Boolean)
}

interface MessageRepository {
    fun getMessages(conversationId: String): Flow<List<Message>>
    fun getPinnedMessages(conversationId: String): Flow<List<Message>>
    suspend fun sendMessage(conversationId: String, text: String, mediaUrl: String? = null, mediaType: String? = null, voiceNoteUrl: String? = null, voiceNoteDurationMs: Long = 0, replyToMessageId: String? = null)
    suspend fun pinMessage(messageId: String, pin: Boolean)
    suspend fun deleteMessage(messageId: String)
    suspend fun markAsRead(messageId: String)
}

interface CallRepository {
    fun getCallHistory(): Flow<List<CallHistory>>
    suspend fun fetchCallHistory()
    suspend fun deleteCall(id: String)
    suspend fun initiateCall(receiverId: String, isVideo: Boolean)
}

interface PresenceRepository {
    fun getUserPresence(userId: String): Flow<UserPresence>
    suspend fun updateUserPresence(status: String)
}

data class UserPresence(
    val userId: String,
    val isOnline: Boolean,
    val lastSeen: Long,
    val isTyping: Boolean = false,
    val typingInConversationId: String? = null
)
