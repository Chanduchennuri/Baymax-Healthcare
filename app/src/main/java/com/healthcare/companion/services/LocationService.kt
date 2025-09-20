package com.healthcare.companion.services

import android.app.Service
import android.content.Intent
import android.os.IBinder

class LocationService : Service() {
    
    override fun onBind(intent: Intent?): IBinder? {
        return null
    }
    
    override fun onCreate() {
        super.onCreate()
        // Initialize location service
    }
    
    override fun onDestroy() {
        super.onDestroy()
        // Cleanup location resources
    }
}
