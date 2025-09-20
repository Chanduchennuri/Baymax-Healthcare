package com.healthcare.companion.viewmodels

import android.graphics.Bitmap
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.healthcare.companion.data.WoundAnalysisResult
import com.healthcare.companion.repository.WoundDiagnosisRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WoundDiagnosisViewModel @Inject constructor(
    private val repository: WoundDiagnosisRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<WoundDiagnosisState>(WoundDiagnosisState.Idle)
    val uiState: StateFlow<WoundDiagnosisState> = _uiState.asStateFlow()
    
    fun analyzeWound(bitmap: Bitmap) {
        viewModelScope.launch {
            _uiState.value = WoundDiagnosisState.Loading
            
            try {
                val result = repository.analyzeWound(bitmap)
                _uiState.value = WoundDiagnosisState.Success(
                    woundType = result.woundType,
                    medicineRecommendations = result.medicineRecommendations,
                    ayurvedicRemedies = result.ayurvedicRemedies
                )
            } catch (e: Exception) {
                _uiState.value = WoundDiagnosisState.Error(e.message ?: "Unknown error occurred")
            }
        }
    }
    
    sealed class WoundDiagnosisState {
        object Idle : WoundDiagnosisState()
        object Loading : WoundDiagnosisState()
        data class Success(
            val woundType: String,
            val medicineRecommendations: List<String>,
            val ayurvedicRemedies: List<String>
        ) : WoundDiagnosisState()
        data class Error(val message: String) : WoundDiagnosisState()
    }
}

