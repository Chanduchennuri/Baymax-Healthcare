package com.healthcare.companion.repository

import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.GET
import retrofit2.http.Path

interface HealthcareApiService {
    
    @POST("api/wound/analyze")
    suspend fun analyzeWound(@Body request: WoundAnalysisRequest): WoundAnalysisResponse
    
    @POST("api/emergency/alert")
    suspend fun sendEmergencyAlert(@Body request: EmergencyAlertRequest): EmergencyAlertResponse
    
    @POST("api/chatbot/message")
    suspend fun sendChatMessage(@Body request: ChatMessageRequest): ChatMessageResponse
    
    @GET("api/user/profile/{userId}")
    suspend fun getUserProfile(@Path("userId") userId: String): UserProfileResponse
}

data class WoundAnalysisRequest(
    val imageBase64: String,
    val timestamp: Long
)

data class WoundAnalysisResponse(
    val woundType: String,
    val medicineRecommendations: List<String>,
    val ayurvedicRemedies: List<String>
)

data class EmergencyAlertRequest(
    val imageBase64: String,
    val location: LocationData,
    val timestamp: Long
)

data class EmergencyAlertResponse(
    val message: String,
    val hospitalsNotified: List<String>
)

data class LocationData(
    val latitude: Double,
    val longitude: Double,
    val address: String
)

data class ChatMessageRequest(
    val message: String,
    val userId: String,
    val timestamp: Long
)

data class ChatMessageResponse(
    val response: String,
    val timestamp: Long
)

data class UserProfileResponse(
    val id: String,
    val name: String,
    val email: String,
    val phone: String,
    val age: Int,
    val bloodType: String
)

