package com.example.ui.reel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.data.auth.AuthRepository
import com.example.data.reel.ReelRepository
import com.example.model.Reel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class ReelsUiState(
    val isLoading: Boolean = false,
    val reels: List<Reel> = emptyList(),
    val error: String? = null
)

class ReelsViewModel(
    private val reelRepository: ReelRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ReelsUiState(isLoading = true))
    val uiState: StateFlow<ReelsUiState> = _uiState.asStateFlow()

    init {
        loadReels()
    }

    private fun loadReels() {
        val currentUserId = authRepository.getCurrentUserId() ?: return
        
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            val result = reelRepository.getReels(currentUserId)
            
            if (result.isSuccess) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    reels = result.getOrNull() ?: emptyList()
                )
            } else {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = result.exceptionOrNull()?.message ?: "Failed to load reels"
                )
            }
        }
    }

    fun likeReel(reelId: String) {
        val currentUserId = authRepository.getCurrentUserId() ?: return
        viewModelScope.launch {
            val currentReels = _uiState.value.reels
            val updatedReels = currentReels.map { 
                if (it.id == reelId) it.copy(isLikedByMe = true, likesCount = it.likesCount + 1) else it 
            }
            _uiState.value = _uiState.value.copy(reels = updatedReels)
            
            val result = reelRepository.likeReel(reelId, currentUserId)
            if (result.isFailure) {
                _uiState.value = _uiState.value.copy(reels = currentReels)
            }
        }
    }

    fun unlikeReel(reelId: String) {
        val currentUserId = authRepository.getCurrentUserId() ?: return
        viewModelScope.launch {
            val currentReels = _uiState.value.reels
            val updatedReels = currentReels.map { 
                if (it.id == reelId) it.copy(isLikedByMe = false, likesCount = it.likesCount - 1) else it 
            }
            _uiState.value = _uiState.value.copy(reels = updatedReels)
            
            val result = reelRepository.unlikeReel(reelId, currentUserId)
            if (result.isFailure) {
                _uiState.value = _uiState.value.copy(reels = currentReels)
            }
        }
    }
}

class ReelsViewModelFactory(
    private val reelRepository: ReelRepository,
    private val authRepository: AuthRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        if (modelClass.isAssignableFrom(ReelsViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ReelsViewModel(reelRepository, authRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
