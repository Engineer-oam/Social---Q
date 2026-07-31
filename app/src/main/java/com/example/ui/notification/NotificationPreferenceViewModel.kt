package com.example.ui.notification

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.data.notification.NotificationRepository
import com.example.model.notification.NotificationPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class NotificationPreferenceUiState(
    val preferences: NotificationPreferences = NotificationPreferences(),
    val isLoading: Boolean = false,
    val error: String? = null
)

class NotificationPreferenceViewModel(
    private val notificationRepository: NotificationRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(NotificationPreferenceUiState(isLoading = true))
    val uiState: StateFlow<NotificationPreferenceUiState> = _uiState.asStateFlow()

    init {
        loadPreferences()
    }

    private fun loadPreferences() {
        viewModelScope.launch {
            notificationRepository.getPreferences().collect { prefs ->
                _uiState.update { it.copy(preferences = prefs, isLoading = false) }
            }
        }
    }

    fun updatePreferences(newPrefs: NotificationPreferences) {
        viewModelScope.launch {
            notificationRepository.updatePreferences(newPrefs)
        }
    }
}

class NotificationPreferenceViewModelFactory(
    private val repository: NotificationRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        if (modelClass.isAssignableFrom(NotificationPreferenceViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return NotificationPreferenceViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
