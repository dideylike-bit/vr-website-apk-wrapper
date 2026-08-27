# VR Website APK Wrapper

Convert your Lovable website into a standalone Android APK with file manager and archive support!

## 🎮 Features

- **Website Viewer** - Load your Lovable website (https://fun-project-builder-29.lovable.app/) unchanged
- **File Manager** - Browse device storage and files
- **Archive Support** - View ZIP and RAR files
- **VR Ready** - Optimized for Meta Quest headsets
- **Offline HTML** - Load local HTML files
- **Website Loader** - Open any website from internet

## 📋 Requirements

- Android Studio
- Java 11+
- Android SDK API 34+
- Meta Quest device (optional) or Android emulator

## 🚀 Quick Start

1. Clone this repository
2. Open in Android Studio
3. Connect your device or start emulator
4. Click "Run" (green play button)
5. App installs automatically

See `BUILD_INSTRUCTIONS.md` for detailed steps.

## 📁 Project Structure

```
vr-website-apk-wrapper/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/vrwebsite/app/
│   │   │   │   └── MainActivity.java
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   ├── values/
│   │   │   │   └── drawable/
│   │   │   └── AndroidManifest.xml
│   └── build.gradle
├── build.gradle
├── settings.gradle
└── BUILD_INSTRUCTIONS.md
```

## 🎯 How It Works

1. **WebView** loads your website at launch
2. **File Manager** button provides access to device storage
3. **Toggle** between website and file browser
4. **Support** for HTML files, archives, and more

## ⚙️ Customization

### Change Default Website
Edit `MainActivity.java`:
```java
loadWebsite("https://your-website.com/");
```

### Change App Name
Edit `app/src/main/res/values/strings.xml`:
```xml
<string name="app_name">Your App Name</string>
```

### Add Custom Icon
Replace `app/src/main/res/mipmap-*/ic_launcher.png`

## 🔧 Building Release APK

```bash
# Generate release build
./gradlew assembleRelease

# Sign the APK
keytool -genkey -v -keystore release.keystore -keyalg RSA -keysize 2048 -validity 10000
jarsigner -keystore release.keystore app/build/outputs/apk/release/app-release-unsigned.apk

# Align APK
zipalign -v 4 app/build/outputs/apk/release/app-release-unsigned.apk app-release.apk
```

Final APK: `app-release.apk`

## 📱 Installation

### On Meta Quest via ADB
```bash
adb install app-release.apk
```

### On Android Device
- Transfer APK to device
- Open file manager
- Tap APK to install
- Grant permissions when prompted

## 🔐 Permissions

- `INTERNET` - Load websites
- `READ_EXTERNAL_STORAGE` - Browse files
- `WRITE_EXTERNAL_STORAGE` - Download files
- `MANAGE_EXTERNAL_STORAGE` - Full file access (Android 11+)

## 🆘 Troubleshooting

**Website won't load?**
- Check internet connection
- Verify URL in MainActivity.java

**File manager not working?**
- Grant storage permissions in device settings
- On Android 11+: Allow "All files access"

**Build errors?**
- Run `./gradlew clean build`
- Update Android Studio
- Check Java version is 11+

## 📄 License

This project is provided as-is. Your website content remains unchanged.

## 🎨 VR Optimization

- Landscape orientation for VR headsets
- Large touch targets for controllers
- High contrast UI for headset displays
- Optimized WebView settings

---

**Your website is loaded 100% unchanged inside this APK!**