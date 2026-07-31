package com.example.ui.call

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.data.messaging.CallRepository
import com.example.model.messaging.CallHistory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CallUiState(
    val callHistory: List<CallHistory> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

class CallViewModel(
    private val callRepository: CallRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CallUiState(isLoading = true))
    val uiState: StateFlow<CallUiState> = _uiState.asStateFlow()

    init {
        loadHistory()
    }

    private fun loadHistory() {
        viewModelScope.launch {
            callRepository.fetchCallHistory()
            callRepository.getCallHistory().collect { history ->
                _uiState.update { it.copy(callHistory = history, isLoading = false) }
            }
        }
    }

    fun initiateCall(receiverId: String, isVideo: Boolean) {
        viewModelScope.launch {
            callRepository.initiateCall(receiverId, isVideo)
        }
    }

    fun deleteCall(id: String) {
        viewModelScope.launch {
            callRepository.deleteCall(id)
        }
    }
}

class CallViewModelFactory(
    private val callRepository: CallRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        if (modelClass.isAssignableFrom(CallViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CallViewModel(callRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
