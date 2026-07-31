package com.example.ui.feed

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.data.auth.AuthRepository
import com.example.data.post.PostRepository
import com.example.data.story.StoryRepository
import com.example.model.Post
import com.example.model.Story
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class FeedUiState(
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val posts: List<Post> = emptyList(),
    val stories: List<Story> = emptyList(),
    val error: String? = null
)

class FeedViewModel(
    private val postRepository: PostRepository,
    private val storyRepository: StoryRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(FeedUiState(isLoading = true))
    val uiState: StateFlow<FeedUiState> = _uiState.asStateFlow()

    init {
        loadFeed()
    }

    fun loadFeed(isRefresh: Boolean = false) {
        val currentUserId = authRepository.getCurrentUserId() ?: return
        
        viewModelScope.launch {
            if (isRefresh) {
                _uiState.value = _uiState.value.copy(isRefreshing = true, error = null)
            } else {
                _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            }
            
            // Fetch stories and posts concurrently
            val storiesResult = storyRepository.getStories(currentUserId)
            val postsResult = postRepository.getFeed(currentUserId)
            
            val stories = storiesResult.getOrNull() ?: emptyList()
            val posts = postsResult.getOrNull() ?: emptyList()
            
            _uiState.value = _uiState.value.copy(
                isLoading = false,
                isRefreshing = false,
                stories = stories,
                posts = posts,
                error = if (postsResult.isFailure && storiesResult.isFailure) "Failed to load feed" else null
            )
        }
    }

    fun likePost(postId: String) {
        val currentUserId = authRepository.getCurrentUserId() ?: return
        viewModelScope.launch {
            // Optimistic update
            val currentPosts = _uiState.value.posts
            val updatedPosts = currentPosts.map { 
                if (it.id == postId) it.copy(isLikedByMe = true, likesCount = it.likesCount + 1) else it 
            }
            _uiState.value = _uiState.value.copy(posts = updatedPosts)
            
            val result = postRepository.likePost(postId, currentUserId)
            if (result.isFailure) {
                // Revert
                _uiState.value = _uiState.value.copy(posts = currentPosts)
            }
        }
    }

    fun unlikePost(postId: String) {
        val currentUserId = authRepository.getCurrentUserId() ?: return
        viewModelScope.launch {
            // Optimistic update
            val currentPosts = _uiState.value.posts
            val updatedPosts = currentPosts.map { 
                if (it.id == postId) it.copy(isLikedByMe = false, likesCount = it.likesCount - 1) else it 
            }
            _uiState.value = _uiState.value.copy(posts = updatedPosts)
            
            val result = postRepository.unlikePost(postId, currentUserId)
            if (result.isFailure) {
                // Revert
                _uiState.value = _uiState.value.copy(posts = currentPosts)
            }
        }
    }
}

class FeedViewModelFactory(
    private val postRepository: PostRepository,
    private val storyRepository: StoryRepository,
    private val authRepository: AuthRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        if (modelClass.isAssignableFrom(FeedViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return FeedViewModel(postRepository, storyRepository, authRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
