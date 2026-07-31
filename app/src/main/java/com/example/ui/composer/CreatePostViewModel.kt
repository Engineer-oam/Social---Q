package com.example.ui.composer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.data.auth.AuthRepository
import com.example.data.post.PostRepository
import com.example.model.Post
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID

data class CreatePostUiState(
    val content: String = "",
    val mediaUrls: List<String> = emptyList(),
    val isPosting: Boolean = false,
    val isSuccess: Boolean = false,
    val error: String? = null
)

class CreatePostViewModel(
    private val postRepository: PostRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CreatePostUiState())
    val uiState: StateFlow<CreatePostUiState> = _uiState.asStateFlow()

    fun updateContent(content: String) {
        _uiState.value = _uiState.value.copy(content = content)
    }

    fun addMediaUrl(url: String) {
        val currentUrls = _uiState.value.mediaUrls.toMutableList()
        currentUrls.add(url)
        _uiState.value = _uiState.value.copy(mediaUrls = currentUrls)
    }

    fun removeMediaUrl(url: String) {
        val currentUrls = _uiState.value.mediaUrls.toMutableList()
        currentUrls.remove(url)
        _uiState.value = _uiState.value.copy(mediaUrls = currentUrls)
    }

    fun createPost() {
        val currentUserId = authRepository.getCurrentUserId() ?: return
        val state = _uiState.value
        
        if (state.content.isBlank() && state.mediaUrls.isEmpty()) return

        viewModelScope.launch {
            _uiState.value = state.copy(isPosting = true, error = null)
            
            val newPost = Post(
                id = UUID.randomUUID().toString(),
                authorId = currentUserId,
                content = state.content,
                mediaUrls = state.mediaUrls,
                createdAt = java.time.Instant.now().toString()
            )
            
            val result = postRepository.createPost(newPost)
            
            if (result.isSuccess) {
                _uiState.value = _uiState.value.copy(isPosting = false, isSuccess = true)
            } else {
                _uiState.value = _uiState.value.copy(
                    isPosting = false, 
                    error = result.exceptionOrNull()?.message ?: "Failed to post"
                )
            }
        }
    }
}

class CreatePostViewModelFactory(
    private val postRepository: PostRepository,
    private val authRepository: AuthRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        if (modelClass.isAssignableFrom(CreatePostViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CreatePostViewModel(postRepository, authRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
