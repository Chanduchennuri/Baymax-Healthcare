@echo off
echo ========================================
echo Healthcare Companion - Android Setup
echo ========================================
echo.

echo Checking project structure...
if not exist "app\src\main\java\com\healthcare\companion" (
    echo Creating Java package structure...
    mkdir "app\src\main\java\com\healthcare\companion" 2>nul
)

if not exist "app\src\main\res" (
    echo Creating resources directory...
    mkdir "app\src\main\res" 2>nul
)

echo.
echo Project structure verified!
echo.
echo Next steps:
echo 1. Open Android Studio
echo 2. Select "Open an existing project"
echo 3. Navigate to: %CD%
echo 4. Click "OK" to open the project
echo 5. Wait for Gradle sync to complete
echo 6. Connect your Android device via USB
echo 7. Enable USB Debugging on your device
echo 8. Click Run button (green play icon)
echo.
echo For detailed instructions, see SETUP_GUIDE.md
echo.
pause
