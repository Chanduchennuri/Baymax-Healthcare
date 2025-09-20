@echo off
echo ========================================
echo Healthcare Companion - Clean & Rebuild
echo ========================================
echo.

echo Cleaning project...
if exist "app\build" (
    rmdir /s /q "app\build"
    echo Removed app\build directory
)

if exist "build" (
    rmdir /s /q "build"
    echo Removed build directory
)

if exist ".gradle" (
    rmdir /s /q ".gradle"
    echo Removed .gradle directory
)

echo.
echo Project cleaned successfully!
echo.
echo Next steps:
echo 1. Open Android Studio
echo 2. Open the project: %CD%
echo 3. Wait for Gradle sync to complete
echo 4. If sync fails, try: File ^> Invalidate Caches ^> Restart
echo 5. Build the project: Build ^> Rebuild Project
echo.
echo Configuration updated for Android Studio 16:
echo - Gradle 8.4
echo - Android Gradle Plugin 8.2.0
echo - Kotlin 1.9.20
echo - Hilt 2.48
echo.
pause
