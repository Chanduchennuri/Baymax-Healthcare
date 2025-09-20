package com.healthcare.companion.viewmodels

import android.graphics.Bitmap
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.healthcare.companion.repository.EmergencyRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EmergencyViewModel @Inject constructor(
    private val repository: EmergencyRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<EmergencyState>(EmergencyState.Idle)
    val uiState: StateFlow<EmergencyState> = _uiState.asStateFlow()
    
    fun sendEmergencyAlert(bitmap: Bitmap) {
        viewModelScope.launch {
            _uiState.value = EmergencyState.Loading
            
            try {
                val result = repository.sendEmergencyAlert(bitmap)
                _uiState.value = EmergencyState.Success(result.message)
            } catch (e: Exception) {
                _uiState.value = EmergencyState.Error(e.message ?: "Failed to send emergency alert")
            }
        }
    }
    
    fun callEmergencyServices() {
        viewModelScope.launch {
            try {
                repository.callEmergencyServices()
                _uiState.value = EmergencyState.Success("Emergency services contacted")
            } catch (e: Exception) {
                _uiState.value = EmergencyState.Error(e.message ?: "Failed to contact emergency services")
            }
        }
    }
    
    sealed class EmergencyState {
        object Idle : EmergencyState()
        object Loading : EmergencyState()
        data class Success(val message: String) : EmergencyState()
        data class Error(val message: String) : EmergencyState()
    }
}

