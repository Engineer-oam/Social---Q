package com.example.data.messaging

import com.example.data.local.dao.ConversationDao
import com.example.data.local.dao.MessageDao
import com.example.data.local.dao.CallHistoryDao
import com.example.data.local.entity.toDomainModel
import com.example.data.local.entity.toEntity
import com.example.model.messaging.CallHistory
import com.example.model.messaging.CallType
import com.example.model.messaging.Conversation
import com.example.model.messaging.Message
import com.example.model.messaging.MessageStatus
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import java.util.UUID

class ConversationRepositoryImpl(
    private val conversationDao: ConversationDao,
    private val messagingService: MessagingServiceImpl
) : ConversationRepository {

    override fun getActiveConversations(): Flow<List<Conversation>> {
        return conversationDao.getActiveConversations().map { entities ->
            entities.map { it.toDomainModel() }
        }
    }

    override fun getMessageRequests(): Flow<List<Conversation>> {
        return conversationDao.getMessageRequests().map { entities ->
            entities.map { it.toDomainModel() }
        }
    }

    override fun getArchivedConversations(): Flow<List<Conversation>> {
        return conversationDao.getArchivedConversations().map { entities ->
            entities.map { it.toDomainModel() }
        }
    }

    override fun getConversation(id: String): Flow<Conversation?> {
        return conversationDao.getConversation(id).map { it?.toDomainModel() }
    }

    override suspend fun fetchConversations() {
        val result = messagingService.fetchConversations()
        result.getOrNull()?.let { convs ->
            conversationDao.insertConversations(convs.map { it.toEntity() })
        }
    }

    override suspend fun archiveConversation(id: String, archive: Boolean) {
        conversationDao.updateArchived(id, archive)
    }

    override suspend fun pinConversation(id: String, pin: Boolean) {
        conversationDao.updatePinned(id, pin)
    }

    override suspend fun muteConversation(id: String, mute: Boolean) {
        conversationDao.updateMuted(id, mute)
    }
}

class MessageRepositoryImpl(
    private val messageDao: MessageDao,
    private val messagingService: MessagingServiceImpl
) : MessageRepository {

    override fun getMessages(conversationId: String): Flow<List<Message>> {
        // Trigger a fetch in background
        kotlinx.coroutines.CoroutineScope(kotlinx.coroutines.Dispatchers.IO).launch {
            val result = messagingService.fetchMessages(conversationId)
            result.getOrNull()?.let { msgs ->
                messageDao.insertMessages(msgs.map { it.toEntity() })
            }
        }
        return messageDao.getMessagesForConversation(conversationId).map { entities ->
            entities.map { it.toDomainModel() }
        }
    }

    override fun getPinnedMessages(conversationId: String): Flow<List<Message>> {
        return messageDao.getPinnedMessages(conversationId).map { entities ->
            entities.map { it.toDomainModel() }
        }
    }

    override suspend fun sendMessage(
        conversationId: String,
        text: String,
        mediaUrl: String?,
        mediaType: String?,
        voiceNoteUrl: String?,
        voiceNoteDurationMs: Long,
        replyToMessageId: String?
    ) {
        val message = Message(
            id = UUID.randomUUID().toString(),
            conversationId = conversationId,
            senderId = "me", // Assuming "me" is the current user
            text = text,
            mediaUrl = mediaUrl,
            mediaType = mediaType,
            voiceNoteUrl = voiceNoteUrl,
            voiceNoteDurationMs = voiceNoteDurationMs,
            timestamp = System.currentTimeMillis(),
            status = MessageStatus.SENDING,
            replyToMessageId = replyToMessageId
        )
        
        messageDao.insertMessage(message.toEntity())
        
        val result = messagingService.sendMessage(message)
        if (result.isSuccess) {
            messageDao.updateMessageStatus(message.id, MessageStatus.SENT.name)
        } else {
            messageDao.updateMessageStatus(message.id, MessageStatus.FAILED.name)
        }
    }

    override suspend fun pinMessage(messageId: String, pin: Boolean) {
        messageDao.updateMessagePinned(messageId, pin)
    }

    override suspend fun deleteMessage(messageId: String) {
        messageDao.deleteMessage(messageId)
    }

    override suspend fun markAsRead(messageId: String) {
        messageDao.updateMessageStatus(messageId, MessageStatus.READ.name)
    }
}

class CallRepositoryImpl(
    private val callHistoryDao: CallHistoryDao,
    private val messagingService: MessagingServiceImpl
) : CallRepository {

    override fun getCallHistory(): Flow<List<CallHistory>> {
        return callHistoryDao.getCallHistory().map { entities ->
            entities.map { it.toDomainModel() }
        }
    }

    override suspend fun fetchCallHistory() {
        val result = messagingService.fetchCallHistory()
        result.getOrNull()?.let { calls ->
            calls.forEach { callHistoryDao.insertCall(it.toEntity()) }
        }
    }

    override suspend fun deleteCall(id: String) {
        callHistoryDao.deleteCall(id)
    }

    override suspend fun initiateCall(receiverId: String, isVideo: Boolean) {
        val call = CallHistory(
            id = UUID.randomUUID().toString(),
            callerId = "me",
            receiverId = receiverId,
            type = if (isVideo) CallType.VIDEO else CallType.VOICE,
            timestamp = System.currentTimeMillis(),
            isMissed = false
        )
        callHistoryDao.insertCall(call.toEntity())
    }
}
