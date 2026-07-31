package com.example.ui.follower

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.data.follower.FollowerRepository
import com.example.model.Profile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class FollowerUiState(
    val isLoading: Boolean = false,
    val followers: List<Profile> = emptyList(),
    val following: List<Profile> = emptyList(),
    val error: String? = null
)

class FollowersViewModel(
    private val followerRepository: FollowerRepository,
    private val userId: String
) : ViewModel() {

    private val _uiState = MutableStateFlow(FollowerUiState(isLoading = true))
    val uiState: StateFlow<FollowerUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            val followersResult = followerRepository.getFollowers(userId)
            val followingResult = followerRepository.getFollowing(userId)
            
            if (followersResult.isSuccess && followingResult.isSuccess) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    followers = followersResult.getOrDefault(emptyList()),
                    following = followingResult.getOrDefault(emptyList())
                )
            } else {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Failed to load follower data"
                )
            }
        }
    }
    
    fun toggleFollow(profile: Profile, isFollowing: Boolean) {
        viewModelScope.launch {
            // Optimistically update
            val result = if (isFollowing) {
                followerRepository.unfollowUser("current_user_id", profile.id) // Need actual current user ID here
            } else {
                followerRepository.followUser("current_user_id", profile.id)
            }
            
            if (result.isSuccess) {
                loadData()
            }
        }
    }
}

class FollowersViewModelFactory(
    private val followerRepository: FollowerRepository,
    private val userId: String
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        if (modelClass.isAssignableFrom(FollowersViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return FollowersViewModel(followerRepository, userId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
