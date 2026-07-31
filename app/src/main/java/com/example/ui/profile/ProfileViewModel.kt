package com.example.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.auth.AuthRepository
import com.example.data.profile.ProfileRepository
import com.example.model.Profile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

data class ProfileUiState(
    val isLoading: Boolean = false,
    val profile: Profile? = null,
    val error: String? = null,
    val isRefreshing: Boolean = false,
    val isOffline: Boolean = false
)

class ProfileViewModel(
    private val profileRepository: ProfileRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState(isLoading = true))
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()
    
    private val currentUserId = authRepository.getCurrentUserId()

    init {
        if (currentUserId != null) {
            loadProfile(currentUserId)
        } else {
            _uiState.value = ProfileUiState(error = "User not logged in")
        }
    }

    private fun loadProfile(userId: String) {
        viewModelScope.launch {
            // Subscribe to local cache
            launch {
                profileRepository.getProfileFlow(userId).collectLatest { cachedProfile ->
                    if (cachedProfile != null) {
                        _uiState.value = _uiState.value.copy(
                            profile = cachedProfile,
                            isLoading = false
                        )
                    }
                }
            }
            
            // Fetch from network
            fetchProfileFromNetwork(userId)
        }
    }

    fun refreshProfile() {
        if (currentUserId == null) return
        
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isRefreshing = true)
            fetchProfileFromNetwork(currentUserId)
        }
    }

    private suspend fun fetchProfileFromNetwork(userId: String) {
        val result = profileRepository.fetchProfile(userId)
        if (result.isFailure) {
            _uiState.value = _uiState.value.copy(
                error = result.exceptionOrNull()?.message ?: "Failed to fetch profile",
                isOffline = true,
                isLoading = false,
                isRefreshing = false
            )
        } else {
            _uiState.value = _uiState.value.copy(
                isOffline = false,
                isLoading = false,
                isRefreshing = false,
                error = null
            )
        }
    }
}
