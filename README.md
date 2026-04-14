# 🎵 Advanced Audio Mixer

Professional-grade audio mixer for Android with multiband EQ, delay effects, and distortion control.

## ✨ Features

- **5-Band Equalizer** - Professional EQ with frequency bands at 60Hz, 250Hz, 1kHz, 4kHz, 16kHz (±20dB range)
- **Delay Effect** - Adjustable delay time (10-5000ms) with feedback control
- **Distortion Effect** - Drive, tone, and level control for creative sound shaping
- **Master Volume** - Overall output level control (0-100%)
- **Real-time Controls** - Instant feedback with visual sliders
- **Modern UI** - Dark theme with intuitive Material Design

## 📥 APK Download

**Ready-to-use APK:** `app/build/outputs/apk/release/app-release.apk`

### Installation Steps

1. **Download the APK** from the releases section or build it yourself
2. **Enable Unknown Sources** on your Android device (Settings → Security)
3. **Transfer APK** to your device or use adb:
   ```bash
   adb install app/build/outputs/apk/release/app-release.apk
   ```
4. **Launch** the app from your app drawer

## 🔨 Building from Source

### Quick Build with Docker
```bash
./build-apk.sh
```

### Manual Build
```bash
# Set Android SDK path
export ANDROID_HOME=/path/to/android-sdk

# Build release APK
./gradlew assembleRelease

# Find APK at:
# app/build/outputs/apk/release/app-release.apk
```

See [BUILD_INSTRUCTIONS.md](BUILD_INSTRUCTIONS.md) for detailed build instructions.

## 📋 Project Structure

```
├── app/
│   ├── src/main/
│   │   ├── java/com/example/audiomixer/
│   │   │   ├── MainActivity.java           # Main UI Activity
│   │   │   ├── AudioMixer.java             # Audio mixer core
│   │   │   ├── MultibandEQ.java            # 5-Band EQ
│   │   │   ├── DelayEffect.java            # Delay processor
│   │   │   └── DistortionEffect.java       # Distortion processor
│   │   └── res/                            # Android resources
│   └── build.gradle
├── build.gradle
├── Dockerfile                              # Docker build environment
├── build-apk.sh                           # Build script
└── BUILD_INSTRUCTIONS.md                  # Detailed build guide
```

## 🎮 Usage

1. **Open the App** - Launch Advanced Audio Mixer
2. **Adjust Master Volume** - Use master volume slider
3. **Apply EQ** - Adjust individual frequency bands
4. **Add Effects**:
   - Enable distortion and adjust drive
   - Set delay time and feedback
5. **Reset** - Click "Reset All" to return to default settings

## 🔐 Permissions

- `RECORD_AUDIO` - To record and process audio
- `MODIFY_AUDIO_SETTINGS` - To control audio parameters

## 💻 System Requirements

- **Android Version:** 5.0 (API 21) or higher
- **RAM:** 128MB minimum (256MB recommended)
- **Storage:** 5MB minimum

## 🛠️ Development

### Technologies
- **Language:** Java
- **Build System:** Gradle 8.1.0
- **Android SDK:** 34
- **Minimum SDK:** 21

### Quick Start for Developers
```bash
# Clone repository
git clone https://github.com/Maci3k92/Miksuj-sukoo.git
cd Miksuj-sukoo

# Convert to Android Studio project
# File → Open → Select this directory

# Or build from command line
./gradlew build
```

## 📄 License

MIT License - Feel free to use and modify

## 👨‍💻 Author

Maci3k92 - Advanced Audio Processing for Android

---

**Note:** This is the complete Android source code and build configuration. For pre-built APK, download from the releases page or build using the provided scripts.