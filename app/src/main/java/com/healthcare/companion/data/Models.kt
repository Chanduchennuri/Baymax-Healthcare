package com.healthcare.companion.data

data class WoundAnalysisResult(
    val woundType: String,
    val medicineRecommendations: List<String>,
    val ayurvedicRemedies: List<String>
)

data class UserProfile(
    val id: String,
    val name: String,
    val email: String,
    val phone: String,
    val age: Int,
    val bloodType: String
)

data class EmergencyAlert(
    val id: String,
    val imageUrl: String,
    val location: String,
    val timestamp: Long,
    val status: String
)
