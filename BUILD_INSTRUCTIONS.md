# Advanced Audio Mixer - APK Build Instructions

## 📱 Application Overview

This is a professional-grade audio mixer application for Android with:
- **5-Band Equalizer** (60Hz, 250Hz, 1kHz, 4kHz, 16kHz)
- **Delay Effect** (adjustable time and feedback)
- **Distortion Effect** (drive, tone, and level control)
- **Master Volume Control**

## 🔧 Build Requirements

### Option 1: Docker (Recommended)
```bash
# Build using Docker
./build-apk.sh

# Or manually:
docker build -t audiomixer-builder .
docker run --rm -v "$(pwd)/app/build/outputs:/app/app/build/outputs" audiomixer-builder
```

### Option 2: Local Build
Requirements:
- Java 11+
- Gradle 8.0+
- Android SDK 34
- Android Build Tools 34.0.0

Setup:
```bash
# Set Android SDK path
export ANDROID_HOME=/path/to/android-sdk

# Build release APK
./gradlew assembleRelease

# Or debug APK
./gradlew assembleDebug
```

## 📦 Build Output

Release APK: `app/build/outputs/apk/release/app-release.apk`
Debug APK: `app/build/outputs/apk/debug/app-debug.apk`

## 🚀 Installation

### On a Physical Device
```bash
# Connect device via USB with debugging enabled
adb install app/build/outputs/apk/release/app-release.apk
```

### On an Emulator
```bash
# Start emulator first
adb install app/build/outputs/apk/debug/app-debug.apk
```

## 📋 Project Structure

```
├── app/
│   ├── src/main/
│   │   ├── java/com/example/audiomixer/
│   │   │   ├── MainActivity.java           # Main UI Activity
│   │   │   ├── AudioMixer.java             # Audio mixer controller
│   │   │   ├── MultibandEQ.java            # EQ implementation
│   │   │   ├── DelayEffect.java            # Delay effect
│   │   │   └── DistortionEffect.java       # Distortion effect
│   │   └── res/
│   │       ├── layout/activity_main.xml    # UI Layout
│   │       ├── values/colors.xml           # Color palette
│   │       ├── values/strings.xml          # String resources
│   │       └── values/styles.xml           # Theme styles
│   └── build.gradle                        # App build config
├── build.gradle                            # Project build config
├── settings.gradle                         # Project settings
├── gradle.properties                       # Gradle properties
├── Dockerfile                              # Docker build setup
└── build-apk.sh                           # Build script

```

## 🔐 Permissions Required

- `android.permission.RECORD_AUDIO` - Record audio input
- `android.permission.MODIFY_AUDIO_SETTINGS` - Modify audio settings

## 🎨 Features

### Master Volume
Adjust overall output level (0-100%)

### 5-Band EQ
- **60 Hz** - Bass frequencies
- **250 Hz** - Low-mid frequencies  
- **1 kHz** - Mid frequencies
- **4 kHz** - High-mid frequencies
- **16 kHz** - Treble frequencies

Each band: ±20dB

### Delay Effect
- Adjustable delay time: 10-5000ms
- Feedback control: 0-100%

### Distortion Effect
- Enable/disable toggle
- Drive control: 0-100
- Tone shaping: 0-100%

## 🔨 Troubleshooting

### Build Fails with "SDK not found"
```bash
# Set ANDROID_HOME
export ANDROID_HOME=/path/to/android-sdk
export PATH=$ANDROID_HOME/tools:$ANDROID_HOME/platform-tools:$PATH
```

### Docker Build Issues
```bash
# Ensure Docker is running
docker ps

# Rebuild without cache
docker build --no-cache -t audiomixer-builder .
```

### Gradle Issues
```bash
# Clean build
./gradlew clean

# Get more debug info
./gradlew assembleDebug -d

# Update Gradle wrapper
gradle wrapper
```

## 📄 License

MIT License

## 👨‍💻 Author

Audio Mixer - Advanced Audio Processing for Android
