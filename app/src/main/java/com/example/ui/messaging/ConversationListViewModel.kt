package com.example.ui.messaging

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.data.messaging.ConversationRepository
import com.example.model.messaging.Conversation
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ConversationListUiState(
    val activeConversations: List<Conversation> = emptyList(),
    val archivedConversations: List<Conversation> = emptyList(),
    val messageRequests: List<Conversation> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

class ConversationListViewModel(
    private val conversationRepository: ConversationRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ConversationListUiState(isLoading = true))
    val uiState: StateFlow<ConversationListUiState> = _uiState.asStateFlow()

    init {
        loadConversations()
    }

    private fun loadConversations() {
        viewModelScope.launch {
            conversationRepository.fetchConversations()
            
            // Combine flows or just collect them
            launch {
                conversationRepository.getActiveConversations().collect { active ->
                    _uiState.update { it.copy(activeConversations = active, isLoading = false) }
                }
            }
            launch {
                conversationRepository.getArchivedConversations().collect { archived ->
                    _uiState.update { it.copy(archivedConversations = archived) }
                }
            }
            launch {
                conversationRepository.getMessageRequests().collect { requests ->
                    _uiState.update { it.copy(messageRequests = requests) }
                }
            }
        }
    }

    fun archiveConversation(id: String, archive: Boolean) {
        viewModelScope.launch {
            conversationRepository.archiveConversation(id, archive)
        }
    }

    fun pinConversation(id: String, pin: Boolean) {
        viewModelScope.launch {
            conversationRepository.pinConversation(id, pin)
        }
    }

    fun muteConversation(id: String, mute: Boolean) {
        viewModelScope.launch {
            conversationRepository.muteConversation(id, mute)
        }
    }
}

class ConversationListViewModelFactory(
    private val repository: ConversationRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        if (modelClass.isAssignableFrom(ConversationListViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ConversationListViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
