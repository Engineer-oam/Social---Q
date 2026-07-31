package com.example.ui.profile.edit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.data.auth.AuthRepository
import com.example.data.profile.ProfileRepository
import com.example.model.Profile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class EditProfileUiState(
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val isSuccess: Boolean = false,
    val error: String? = null,
    
    // Form fields
    val displayName: String = "",
    val bio: String = "",
    val website: String = "",
    val location: String = "",
    val occupation: String = "",
    val company: String = ""
)

class EditProfileViewModel(
    private val profileRepository: ProfileRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(EditProfileUiState(isLoading = true))
    val uiState: StateFlow<EditProfileUiState> = _uiState.asStateFlow()
    
    private val currentUserId = authRepository.getCurrentUserId()
    private var originalProfile: Profile? = null

    init {
        loadProfile()
    }

    private fun loadProfile() {
        if (currentUserId == null) {
            _uiState.value = _uiState.value.copy(error = "Not authenticated", isLoading = false)
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            val result = profileRepository.fetchProfile(currentUserId)
            
            if (result.isSuccess) {
                val profile = result.getOrNull()
                originalProfile = profile
                
                if (profile != null) {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        displayName = profile.displayName,
                        bio = profile.bio,
                        website = profile.website,
                        location = profile.location,
                        occupation = profile.occupation,
                        company = profile.company
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = "Profile not found"
                    )
                }
            } else {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = result.exceptionOrNull()?.message ?: "Failed to load profile"
                )
            }
        }
    }

    fun updateDisplayName(name: String) {
        _uiState.value = _uiState.value.copy(displayName = name)
    }

    fun updateBio(bio: String) {
        _uiState.value = _uiState.value.copy(bio = bio)
    }

    fun updateWebsite(website: String) {
        _uiState.value = _uiState.value.copy(website = website)
    }

    fun updateLocation(location: String) {
        _uiState.value = _uiState.value.copy(location = location)
    }
    
    fun updateOccupation(occupation: String) {
        _uiState.value = _uiState.value.copy(occupation = occupation)
    }
    
    fun updateCompany(company: String) {
        _uiState.value = _uiState.value.copy(company = company)
    }

    fun saveProfile() {
        val currentProfile = originalProfile ?: return
        
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isSaving = true, error = null)
            
            val updatedProfile = currentProfile.copy(
                displayName = _uiState.value.displayName,
                bio = _uiState.value.bio,
                website = _uiState.value.website,
                location = _uiState.value.location,
                occupation = _uiState.value.occupation,
                company = _uiState.value.company
            )
            
            val result = profileRepository.updateProfile(updatedProfile)
            
            if (result.isSuccess) {
                _uiState.value = _uiState.value.copy(isSaving = false, isSuccess = true)
            } else {
                _uiState.value = _uiState.value.copy(
                    isSaving = false,
                    error = result.exceptionOrNull()?.message ?: "Failed to save profile"
                )
            }
        }
    }
}

class EditProfileViewModelFactory(
    private val profileRepository: ProfileRepository,
    private val authRepository: AuthRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        if (modelClass.isAssignableFrom(EditProfileViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return EditProfileViewModel(profileRepository, authRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
