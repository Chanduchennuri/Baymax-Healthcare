# Healthcare Companion Android App

A comprehensive Android application for personal healthcare management with Ayurvedic medicine diagnosis, emergency accident reporting, and AI chatbot assistance.

## Features

### 🩹 Wound Diagnosis & Ayurvedic Medicine
- Camera-based wound capture and analysis
- AI-powered wound type identification
- Modern medicine recommendations
- Traditional Ayurvedic remedies and treatments
- Detailed treatment instructions

### 🚨 Emergency Accident Reporting
- Real-time accident scene capture
- Automatic location detection
- Instant notification to nearby hospitals
- Emergency services integration
- Quick emergency contact access

### 🤖 AI Healthcare Chatbot
- Intelligent healthcare assistant
- Symptom analysis and guidance
- General health advice
- Real-time chat interface
- Context-aware responses

### 👤 User Profile Management
- Personal medical information storage
- Emergency contact management
- Medical history tracking
- Profile customization

## Architecture

### Frontend (Android)
- **MainActivity**: Entry point with bottom navigation
- **Fragments**: Separate pages for each feature
- **ViewModels**: MVVM architecture with state management
- **Repository Pattern**: Data layer abstraction
- **Dependency Injection**: Hilt for DI

### Backend Services
- **Image Processing API**: ML model for wound/accident analysis
- **Hospital API**: Emergency alert system
- **AI Chatbot API**: Healthcare assistance
- **User Management API**: Authentication and profiles

### Technology Stack
- **Frontend**: Android (Kotlin), CameraX, Retrofit, Room Database
- **ML/AI**: TensorFlow Lite, OpenAI API
- **Backend**: Node.js/Express, MongoDB, Firebase
- **APIs**: RESTful APIs, WebSocket for real-time chat

## Setup Instructions

### Prerequisites
- Android Studio Arctic Fox or later
- Android SDK 24+ (Android 7.0)
- Kotlin 1.9.20+
- Gradle 8.2+

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd HealthcareCompanion
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an existing project"
   - Navigate to the project directory

3. **Sync Project**
   - Android Studio will automatically sync the project
   - Wait for all dependencies to download

4. **Configure API Endpoints**
   - Update `NetworkModule.kt` with your backend API URL
   - Configure API keys for AI services

5. **Build and Run**
   - Connect an Android device or start an emulator
   - Click "Run" or use `Ctrl+R`

### Permissions Required
- `CAMERA`: For wound and accident scene capture
- `ACCESS_FINE_LOCATION`: For emergency location services
- `ACCESS_COARSE_LOCATION`: For approximate location
- `INTERNET`: For API communication
- `POST_NOTIFICATIONS`: For emergency alerts

## Project Structure

```
app/
├── src/main/java/com/healthcare/companion/
│   ├── fragments/           # UI Fragments
│   │   ├── WoundDiagnosisFragment.kt
│   │   ├── EmergencyFragment.kt
│   │   ├── ChatbotFragment.kt
│   │   └── ProfileFragment.kt
│   ├── viewmodels/          # ViewModels
│   │   ├── WoundDiagnosisViewModel.kt
│   │   ├── EmergencyViewModel.kt
│   │   ├── ChatbotViewModel.kt
│   │   └── ProfileViewModel.kt
│   ├── repository/          # Data Layer
│   │   ├── WoundDiagnosisRepository.kt
│   │   ├── EmergencyRepository.kt
│   │   ├── ChatbotRepository.kt
│   │   └── HealthcareApiService.kt
│   ├── data/               # Data Models
│   │   └── Models.kt
│   ├── models/             # Additional Models
│   │   └── ChatMessage.kt
│   ├── adapters/           # RecyclerView Adapters
│   │   └── ChatAdapter.kt
│   ├── di/                 # Dependency Injection
│   │   └── NetworkModule.kt
│   ├── MainActivity.kt
│   └── HealthcareApplication.kt
└── src/main/res/
    ├── layout/             # XML Layouts
    ├── drawable/           # Icons and Images
    ├── values/             # Strings, Colors, Themes
    └── navigation/         # Navigation Graph
```

## Key Features Implementation

### Wound Diagnosis Flow
1. User captures wound image using camera
2. Image is processed by ML model
3. Wound type is identified
4. Medicine recommendations are generated
5. Ayurvedic remedies are suggested

### Emergency Flow
1. User captures accident scene
2. Location is automatically detected
3. Image and location sent to hospital API
4. Nearby hospitals are notified
5. Emergency services are contacted

### AI Chatbot Flow
1. User sends healthcare question
2. Message is processed by AI API
3. Contextual response is generated
4. Response is displayed in chat interface

## Security & Privacy
- Image encryption before transmission
- HIPAA compliance for healthcare data
- User consent for location sharing
- Secure API authentication
- Local data encryption

## Contributing
1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## License
This project is licensed under the MIT License - see the LICENSE file for details.

## Support
For support and questions, please contact the development team or create an issue in the repository.

