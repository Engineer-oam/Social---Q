package com.example.ui.professional

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.data.auth.AuthRepository
import com.example.data.professional.ProfessionalRepository
import com.example.model.ProfessionalProfile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID

data class ProfessionalUiState(
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val error: String? = null,
    val isSuccess: Boolean = false,
    
    val industry: String = "",
    val experienceYears: String = "",
    val education: String = "",
    val skills: String = "",
    val portfolioUrl: String = ""
)

class ProfessionalProfileViewModel(
    private val professionalRepository: ProfessionalRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfessionalUiState(isLoading = true))
    val uiState: StateFlow<ProfessionalUiState> = _uiState.asStateFlow()
    
    private val currentUserId = authRepository.getCurrentUserId()
    private var profileId: String = UUID.randomUUID().toString()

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
            val result = professionalRepository.getProfessionalProfile(currentUserId)
            
            if (result.isSuccess) {
                val profile = result.getOrNull()
                if (profile != null) {
                    profileId = profile.id
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        industry = profile.industry,
                        experienceYears = profile.experienceYears.toString(),
                        education = profile.education,
                        skills = profile.skills,
                        portfolioUrl = profile.portfolioUrl
                    )
                }
            } else {
                // Not found is fine, they just haven't set it up yet.
                _uiState.value = _uiState.value.copy(isLoading = false)
            }
        }
    }

    fun updateIndustry(industry: String) { _uiState.value = _uiState.value.copy(industry = industry) }
    fun updateExperience(exp: String) { _uiState.value = _uiState.value.copy(experienceYears = exp) }
    fun updateEducation(education: String) { _uiState.value = _uiState.value.copy(education = education) }
    fun updateSkills(skills: String) { _uiState.value = _uiState.value.copy(skills = skills) }
    fun updatePortfolio(url: String) { _uiState.value = _uiState.value.copy(portfolioUrl = url) }

    fun saveProfile() {
        if (currentUserId == null) return
        
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isSaving = true, error = null)
            
            val profile = ProfessionalProfile(
                id = profileId,
                userId = currentUserId,
                industry = _uiState.value.industry,
                experienceYears = _uiState.value.experienceYears.toIntOrNull() ?: 0,
                education = _uiState.value.education,
                skills = _uiState.value.skills,
                portfolioUrl = _uiState.value.portfolioUrl
            )
            
            val result = professionalRepository.updateProfessionalProfile(profile)
            
            if (result.isSuccess) {
                _uiState.value = _uiState.value.copy(isSaving = false, isSuccess = true)
            } else {
                _uiState.value = _uiState.value.copy(
                    isSaving = false,
                    error = result.exceptionOrNull()?.message ?: "Failed to save"
                )
            }
        }
    }
}

class ProfessionalProfileViewModelFactory(
    private val professionalRepository: ProfessionalRepository,
    private val authRepository: AuthRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        if (modelClass.isAssignableFrom(ProfessionalProfileViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ProfessionalProfileViewModel(professionalRepository, authRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
