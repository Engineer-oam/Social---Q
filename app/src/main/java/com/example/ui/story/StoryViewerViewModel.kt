package com.example.ui.story

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.data.auth.AuthRepository
import com.example.data.story.StoryRepository
import com.example.model.Story
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class StoryViewerUiState(
    val isLoading: Boolean = false,
    val stories: List<Story> = emptyList(),
    val initialStoryIndex: Int = 0,
    val error: String? = null
)

class StoryViewerViewModel(
    private val storyRepository: StoryRepository,
    private val authRepository: AuthRepository,
    private val initialStoryId: String
) : ViewModel() {

    private val _uiState = MutableStateFlow(StoryViewerUiState(isLoading = true))
    val uiState: StateFlow<StoryViewerUiState> = _uiState.asStateFlow()

    init {
        loadStories()
    }

    private fun loadStories() {
        val currentUserId = authRepository.getCurrentUserId() ?: return
        
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            val result = storyRepository.getStories(currentUserId)
            
            if (result.isSuccess) {
                val stories = result.getOrNull() ?: emptyList()
                val index = stories.indexOfFirst { it.id == initialStoryId }.coerceAtLeast(0)
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    stories = stories,
                    initialStoryIndex = index
                )
            } else {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = result.exceptionOrNull()?.message ?: "Failed to load stories"
                )
            }
        }
    }

    fun markAsViewed(storyId: String) {
        val currentUserId = authRepository.getCurrentUserId() ?: return
        viewModelScope.launch {
            storyRepository.markViewed(storyId, currentUserId)
        }
    }
}

class StoryViewerViewModelFactory(
    private val storyRepository: StoryRepository,
    private val authRepository: AuthRepository,
    private val initialStoryId: String
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        if (modelClass.isAssignableFrom(StoryViewerViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return StoryViewerViewModel(storyRepository, authRepository, initialStoryId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
