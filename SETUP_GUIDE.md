# 🚀 Healthcare Companion - Setup Guide for Android Device

## Prerequisites

### 1. **Android Studio Setup**
- Download and install [Android Studio](https://developer.android.com/studio) (latest version)
- Ensure you have Android SDK 24+ installed
- Install Kotlin plugin if not already included

### 2. **Device Requirements**
- **Android Version**: Android 7.0 (API 24) or higher
- **Camera**: Required for wound capture and emergency features
- **Location Services**: Required for emergency alerts
- **Storage**: At least 100MB free space

### 3. **Enable Developer Options on Your Device**
1. Go to **Settings** > **About Phone**
2. Tap **Build Number** 7 times
3. Go back to **Settings** > **Developer Options**
4. Enable **USB Debugging**
5. Enable **Install via USB** (if available)

## Step-by-Step Setup

### **Step 1: Open Project in Android Studio**

1. **Launch Android Studio**
2. **Select "Open an existing project"**
3. **Navigate to your project folder**: `C:\Users\chand\Android_Zip`
4. **Click "OK"**

### **Step 2: Sync Project**

1. **Wait for Gradle sync** to complete automatically
2. If sync fails, click **"Sync Now"** in the notification bar
3. **Resolve any dependency issues** if they appear

### **Step 3: Connect Your Android Device**

#### **Option A: USB Connection (Recommended)**
1. **Connect your device** to computer via USB cable
2. **Allow USB Debugging** when prompted on your device
3. **Verify connection** in Android Studio:
   - Go to **View** > **Tool Windows** > **Device Manager**
   - Your device should appear in the list

#### **Option B: Wireless Debugging (Android 11+)**
1. **Enable Wireless Debugging** in Developer Options
2. **Connect to same WiFi** as your computer
3. **Pair device** using QR code or IP address

### **Step 4: Configure Build Settings**

1. **Open Build Variants**:
   - Go to **View** > **Tool Windows** > **Build Variants**
   - Select **debug** variant

2. **Check Target Device**:
   - Your connected device should appear in the device dropdown
   - If not, refresh the device list

### **Step 5: Build and Install**

1. **Clean Project** (optional but recommended):
   - Go to **Build** > **Clean Project**
   - Wait for completion

2. **Build Project**:
   - Go to **Build** > **Rebuild Project**
   - Wait for build to complete successfully

3. **Run on Device**:
   - Click the **Run** button (green play icon)
   - Or press **Shift + F10**
   - Select your device when prompted

### **Step 6: Grant Permissions**

When the app launches, you'll need to grant these permissions:

1. **Camera Permission**: Required for wound capture and emergency photos
2. **Location Permission**: Required for emergency alerts
3. **Storage Permission**: Required for saving images
4. **Notification Permission**: Required for emergency alerts

## 🔧 Troubleshooting

### **Common Issues and Solutions**

#### **1. Build Errors**
```
Error: Could not find method implementation()
```
**Solution**: Ensure you're using the correct Gradle version (8.2+)

#### **2. Device Not Detected**
```
No devices found
```
**Solutions**:
- Check USB cable connection
- Enable USB Debugging
- Install device drivers
- Try different USB port

#### **3. Permission Denied**
```
Permission denied for camera/location
```
**Solution**: 
- Go to device **Settings** > **Apps** > **Healthcare Companion**
- Manually grant all permissions

#### **4. App Crashes on Launch**
```
App keeps stopping
```
**Solutions**:
- Check device Android version (must be 7.0+)
- Clear app data and reinstall
- Check for conflicting apps

#### **5. Gradle Sync Issues**
```
Gradle sync failed
```
**Solutions**:
- Check internet connection
- Clear Gradle cache: **File** > **Invalidate Caches**
- Update Android Studio

### **6. Camera Not Working**
```
Camera preview not showing
```
**Solutions**:
- Grant camera permission
- Check if camera is being used by another app
- Restart the app

## 📱 Testing Features

### **1. Wound Diagnosis**
- Tap **"Capture Wound"** button
- Grant camera permission
- Take a photo of any object (for testing)
- Verify analysis results appear

### **2. Emergency Features**
- Tap **"Capture Accident Scene"** button
- Grant location permission
- Take a test photo
- Verify emergency alert simulation

### **3. AI Chatbot**
- Type a health-related question
- Verify AI response appears
- Test different types of questions

### **4. Profile Management**
- View your profile information
- Test navigation between fragments

## 🎯 Performance Tips

### **For Better Performance**:
1. **Close unnecessary apps** on your device
2. **Ensure good lighting** for camera features
3. **Keep device charged** during testing
4. **Use stable internet** for AI features

### **For Development**:
1. **Use debug builds** for testing
2. **Enable logging** in Android Studio
3. **Monitor memory usage** in Profiler
4. **Test on different screen sizes**

## 📞 Support

If you encounter issues:

1. **Check Android Studio logs**:
   - Go to **View** > **Tool Windows** > **Logcat**
   - Look for error messages

2. **Verify device compatibility**:
   - Check Android version
   - Ensure sufficient storage
   - Verify camera functionality

3. **Test with emulator**:
   - Create Android Virtual Device (AVD)
   - Test app functionality
   - Compare with physical device

## 🚀 Next Steps

Once the app is running successfully:

1. **Test all features** thoroughly
2. **Customize API endpoints** for real backend
3. **Add real ML models** for wound analysis
4. **Configure emergency services** integration
5. **Deploy to Google Play Store** (when ready)

---

**Happy Testing! 🎉**

The Healthcare Companion app is now ready to help users with wound diagnosis, emergency reporting, and AI-powered healthcare assistance!
