package com.healthcare.companion.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.healthcare.companion.data.UserProfile
import com.healthcare.companion.repository.ProfileRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val repository: ProfileRepository
) : ViewModel() {
    
    private val _userProfile = MutableStateFlow<UserProfile?>(null)
    val userProfile: StateFlow<UserProfile?> = _userProfile.asStateFlow()
    
    init {
        loadUserProfile()
    }
    
    private fun loadUserProfile() {
        viewModelScope.launch {
            try {
                val profile = repository.getUserProfile()
                _userProfile.value = profile
            } catch (e: Exception) {
                // Handle error - could show default profile or error state
                _userProfile.value = createDefaultProfile()
            }
        }
    }
    
    fun updateProfile(profile: UserProfile) {
        viewModelScope.launch {
            try {
                repository.updateProfile(profile)
                _userProfile.value = profile
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
    
    private fun createDefaultProfile(): UserProfile {
        return UserProfile(
            id = "1",
            name = "User",
            email = "user@example.com",
            phone = "",
            age = 0,
            bloodType = "Unknown"
        )
    }
}

