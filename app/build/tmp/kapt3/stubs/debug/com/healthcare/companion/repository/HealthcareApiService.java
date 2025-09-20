package com.healthcare.companion.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ\u0018\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u0004\u001a\u00020\u000eH\u00a7@\u00a2\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\u0004\u001a\u00020\u0012H\u00a7@\u00a2\u0006\u0002\u0010\u0013\u00a8\u0006\u0014"}, d2 = {"Lcom/healthcare/companion/repository/HealthcareApiService;", "", "analyzeWound", "Lcom/healthcare/companion/repository/WoundAnalysisResponse;", "request", "Lcom/healthcare/companion/repository/WoundAnalysisRequest;", "(Lcom/healthcare/companion/repository/WoundAnalysisRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserProfile", "Lcom/healthcare/companion/repository/UserProfileResponse;", "userId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendChatMessage", "Lcom/healthcare/companion/repository/ChatMessageResponse;", "Lcom/healthcare/companion/repository/ChatMessageRequest;", "(Lcom/healthcare/companion/repository/ChatMessageRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendEmergencyAlert", "Lcom/healthcare/companion/repository/EmergencyAlertResponse;", "Lcom/healthcare/companion/repository/EmergencyAlertRequest;", "(Lcom/healthcare/companion/repository/EmergencyAlertRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface HealthcareApiService {
    
    @retrofit2.http.POST(value = "api/wound/analyze")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object analyzeWound(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.healthcare.companion.repository.WoundAnalysisRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.healthcare.companion.repository.WoundAnalysisResponse> $completion);
    
    @retrofit2.http.POST(value = "api/emergency/alert")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object sendEmergencyAlert(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.healthcare.companion.repository.EmergencyAlertRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.healthcare.companion.repository.EmergencyAlertResponse> $completion);
    
    @retrofit2.http.POST(value = "api/chatbot/message")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object sendChatMessage(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.healthcare.companion.repository.ChatMessageRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.healthcare.companion.repository.ChatMessageResponse> $completion);
    
    @retrofit2.http.GET(value = "api/user/profile/{userId}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getUserProfile(@retrofit2.http.Path(value = "userId")
    @org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.healthcare.companion.repository.UserProfileResponse> $completion);
}