# VR Website APK - Build Instructions

## Features
✅ Loads your Lovable website (https://fun-project-builder-29.lovable.app/) without any modifications
✅ File Manager - Browse device storage
✅ Archive Support - View ZIP/RAR files
✅ VR Optimized - Works on Meta Quest headsets
✅ Website Viewer - Load any website or offline HTML files

## Prerequisites
1. **Android Studio** - Download from https://developer.android.com/studio
2. **Java Development Kit (JDK)** - Version 11 or higher
3. **Android SDK** - API 34 or higher

## Build Steps

### 1. Clone/Download Project
```bash
git clone https://github.com/dideylike-bit/vr-website-apk-wrapper.git
cd vr-website-apk-wrapper
```

### 2. Open in Android Studio
- Open Android Studio
- File → Open → Select this project directory
- Wait for Gradle sync to complete

### 3. Connect Device or Start Emulator
**For Meta Quest:**
- Enable Developer Mode on device
- Connect via USB cable
- Run: `adb devices` to verify connection

**For Emulator:**
- Tools → Device Manager → Create Virtual Device
- Select API 34 or higher
- Start the emulator

### 4. Build & Run
```bash
# Via Android Studio:
- Click the green "Run" button (▶)
- Select your device
- Click "OK"

# Via Command Line:
./gradlew installDebug
```

### 5. Generate Release APK
```bash
./gradlew assembleRelease
```
APK location: `app/build/outputs/apk/release/app-release-unsigned.apk`

### 6. Sign APK (Required for installation)
```bash
# Generate keystore (one time only)
keytool -genkey -v -keystore my-release-key.keystore \
  -keyalg RSA -keysize 2048 -validity 10000 -alias my-key-alias

# Sign APK
jarsigner -verbose -sigalg SHA1withRSA -digestalg SHA1 \
  -keystore my-release-key.keystore \
  app/build/outputs/apk/release/app-release-unsigned.apk my-key-alias

# Align APK (optional but recommended)
zipalign -v 4 app/build/outputs/apk/release/app-release-unsigned.apk \
  app/build/outputs/apk/release/app-release.apk
```

## Installation on Meta Quest

### Option 1: USB Cable
```bash
adb install app/build/outputs/apk/release/app-release.apk
```

### Option 2: Upload to Device
- Copy APK to Quest storage
- Use Sidequest or similar tool
- Install from device

## How to Use

1. **View Website**: App loads your Lovable website by default
2. **Open File Manager**: Tap "Files" button (bottom right)
3. **Browse Files**: Navigate device storage
4. **Load HTML Files**: Select any .html file to view
5. **Archive Files**: View ZIP/RAR file contents
6. **Back to Website**: Tap "Back" button in file manager

## Customization

### Change Default Website
Edit `MainActivity.java` line:
```java
loadWebsite("https://fun-project-builder-29.lovable.app/");
```

### Change App Name
Edit `app/src/main/res/values/strings.xml`:
```xml
<string name="app_name">Your App Name</string>
```

### Add Icons
Replace files in `app/src/main/res/mipmap-*`:
- `ic_launcher.png` - App icon

## Troubleshooting

**Build fails**: 
- Check Java version: `java -version` (need 11+)
- Run: `./gradlew clean build`

**Permission errors**:
- Grant permissions in device settings
- On Android 11+: Allow "All files access"

**Website not loading**:
- Check internet connection
- Verify URL is correct in MainActivity.java

**APK won't install**:
- Ensure APK is signed
- Device storage has space
- Enable "Unknown sources" in settings

## Support
For issues, check Android Studio's Logcat window for error messages.