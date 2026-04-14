#!/bin/bash
# Build script for Advanced Audio Mixer APK

set -e

echo "========================================="
echo "Advanced Audio Mixer APK Builder"
echo "========================================="
echo ""

# Colors
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Check if Docker is available
if command -v docker &> /dev/null; then
    echo -e "${GREEN}✓ Docker found${NC}"
    echo ""
    echo "Building APK using Docker..."
    docker build -t audiomixer-builder .
    docker run --rm -v "$(pwd)/app/build/outputs:/app/app/build/outputs" audiomixer-builder
    
    if [ -f "app/build/outputs/apk/release/app-release.apk" ]; then
        echo -e "${GREEN}✓ APK successfully built!${NC}"
        echo "Location: app/build/outputs/apk/release/app-release.apk"
        ls -lh app/build/outputs/apk/release/app-release.apk
    fi
else
    echo -e "${YELLOW}Docker not found. Attempting local build...${NC}"
    echo ""
    
    # Check for Android SDK
    if [ -z "$ANDROID_HOME" ]; then
        echo -e "${RED}✗ ANDROID_HOME not set${NC}"
        echo ""
        echo "To build locally, please:"
        echo "1. Install Android Studio or Android SDK"
        echo "2. Set ANDROID_HOME environment variable"
        echo "3. Run: ./gradlew assembleRelease"
        exit 1
    fi
    
    echo -e "${GREEN}✓ ANDROID_HOME is set to: $ANDROID_HOME${NC}"
    echo ""
    echo "Building APK..."
    
    if [ ! -f "gradlew" ]; then
        gradle wrapper
    fi
    
    ./gradlew assembleRelease
    
    if [ -f "app/build/outputs/apk/release/app-release-unsigned.apk" ]; then
        echo -e "${GREEN}✓ APK successfully built!${NC}"
        echo "Location: app/build/outputs/apk/release/app-release-unsigned.apk"
        ls -lh app/build/outputs/apk/release/app-release-unsigned.apk
    fi
fi

echo ""
echo "========================================="
echo "Build completed!"
echo "========================================="
