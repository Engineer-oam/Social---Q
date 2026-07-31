package com.example.ui.messaging

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.data.messaging.ConversationRepository
import com.example.data.messaging.MessageRepository
import com.example.model.messaging.Conversation
import com.example.model.messaging.Message
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ChatUiState(
    val conversation: Conversation? = null,
    val messages: List<Message> = emptyList(),
    val pinnedMessages: List<Message> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

class ChatViewModel(
    private val conversationId: String,
    private val conversationRepository: ConversationRepository,
    private val messageRepository: MessageRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ChatUiState(isLoading = true))
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()

    init {
        loadChat()
    }

    private fun loadChat() {
        viewModelScope.launch {
            launch {
                conversationRepository.getConversation(conversationId).collect { conv ->
                    _uiState.update { it.copy(conversation = conv, isLoading = false) }
                }
            }
            launch {
                messageRepository.getMessages(conversationId).collect { msgs ->
                    _uiState.update { it.copy(messages = msgs) }
                }
            }
            launch {
                messageRepository.getPinnedMessages(conversationId).collect { pinned ->
                    _uiState.update { it.copy(pinnedMessages = pinned) }
                }
            }
        }
    }

    fun sendMessage(text: String, mediaUrl: String? = null, mediaType: String? = null, voiceNoteUrl: String? = null, voiceNoteDurationMs: Long = 0, replyToId: String? = null) {
        if (text.isBlank() && mediaUrl == null && voiceNoteUrl == null) return
        viewModelScope.launch {
            messageRepository.sendMessage(
                conversationId = conversationId,
                text = text,
                mediaUrl = mediaUrl,
                mediaType = mediaType,
                voiceNoteUrl = voiceNoteUrl,
                voiceNoteDurationMs = voiceNoteDurationMs,
                replyToMessageId = replyToId
            )
        }
    }

    fun deleteMessage(id: String) {
        viewModelScope.launch {
            messageRepository.deleteMessage(id)
        }
    }

    fun pinMessage(id: String, pin: Boolean) {
        viewModelScope.launch {
            messageRepository.pinMessage(id, pin)
        }
    }

    fun markAsRead(id: String) {
        viewModelScope.launch {
            messageRepository.markAsRead(id)
        }
    }
}

class ChatViewModelFactory(
    private val conversationId: String,
    private val conversationRepository: ConversationRepository,
    private val messageRepository: MessageRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        if (modelClass.isAssignableFrom(ChatViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ChatViewModel(conversationId, conversationRepository, messageRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
