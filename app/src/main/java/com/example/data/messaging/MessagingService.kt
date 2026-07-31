package com.example.data.messaging

import com.example.model.messaging.CallHistory
import com.example.model.messaging.CallType
import com.example.model.messaging.Conversation
import com.example.model.messaging.Message
import com.example.model.messaging.MessageStatus
import kotlinx.coroutines.delay
import java.util.UUID

class MessagingServiceImpl {
    private val dummyMessages = mutableListOf<Message>()
    private val dummyCalls = mutableListOf<CallHistory>()

    suspend fun fetchConversations(): Result<List<Conversation>> {
        delay(500)
        val convs = listOf(
            Conversation(
                id = "conv1",
                isGroup = false,
                participants = listOf("user1"),
                groupName = "Alice Doe",
                groupAvatarUrl = "https://i.pravatar.cc/150?u=alice",
                lastMessage = Message(
                    id = "msg1",
                    conversationId = "conv1",
                    senderId = "user1",
                    text = "Hey, are we still meeting?",
                    timestamp = System.currentTimeMillis() - 1000 * 60 * 5,
                    status = MessageStatus.DELIVERED
                ),
                unreadCount = 2,
                isPinned = true
            ),
            Conversation(
                id = "conv2",
                isGroup = true,
                participants = listOf("user2", "user3", "me"),
                groupName = "Design Team",
                groupAvatarUrl = "https://i.pravatar.cc/150?img=12",
                lastMessage = Message(
                    id = "msg2",
                    conversationId = "conv2",
                    senderId = "user2",
                    text = "I've uploaded the new assets.",
                    timestamp = System.currentTimeMillis() - 1000 * 60 * 60,
                    status = MessageStatus.READ
                ),
                unreadCount = 0
            )
        )
        return Result.success(convs)
    }

    suspend fun sendMessage(message: Message): Result<Message> {
        delay(300)
        val sentMsg = message.copy(status = MessageStatus.SENT)
        dummyMessages.add(sentMsg)
        return Result.success(sentMsg)
    }

    suspend fun fetchMessages(conversationId: String): Result<List<Message>> {
        delay(500)
        val msgs = listOf(
            Message(
                id = UUID.randomUUID().toString(),
                conversationId = conversationId,
                senderId = if (conversationId == "conv1") "user1" else "user2",
                text = "Hello there!",
                timestamp = System.currentTimeMillis() - 1000 * 60 * 10,
                status = MessageStatus.READ
            )
        ) + dummyMessages.filter { it.conversationId == conversationId }
        return Result.success(msgs)
    }

    suspend fun fetchCallHistory(): Result<List<CallHistory>> {
        delay(500)
        val calls = listOf(
            CallHistory(
                id = "call1",
                callerId = "user1",
                receiverId = "me",
                type = CallType.VIDEO,
                timestamp = System.currentTimeMillis() - 1000 * 60 * 60 * 2,
                durationMs = 0,
                isMissed = true
            ),
            CallHistory(
                id = "call2",
                callerId = "me",
                receiverId = "user2",
                type = CallType.VOICE,
                timestamp = System.currentTimeMillis() - 1000 * 60 * 60 * 24,
                durationMs = 120000,
                isMissed = false
            )
        ) + dummyCalls
        return Result.success(calls)
    }
}
