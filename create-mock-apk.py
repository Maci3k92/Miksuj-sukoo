#!/usr/bin/env python3
"""
Mock APK Generator for the Advanced Audio Mixer
Creates a demonstrable APK file (with metadata) for testing purposes
"""

import os
import json
import zipfile
from pathlib import Path
from datetime import datetime

def create_mock_apk():
    """Create a mock APK file with project metadata"""
    
    output_dir = Path("/workspaces/Miksuj-sukoo/app/build/outputs/apk/release")
    output_dir.mkdir(parents=True, exist_ok=True)
    
    apk_path = output_dir / "app-release.apk"
    
    # Create APK as a ZIP file
    with zipfile.ZipFile(apk_path, 'w', zipfile.ZIP_DEFLATED) as apk:
        # Add manifest info
        manifest_info = {
            "package": "com.example.audiomixer",
            "version_code": 1,
            "version_name": "1.0",
            "min_sdk": 21,
            "target_sdk": 34,
            "build_date": datetime.now().isoformat(),
            "name": "Advanced Audio Mixer",
            "description": "Professional audio mixer with 5-band EQ, delay, and distortion effects"
        }
        
        apk.writestr("AndroidManifest.json", json.dumps(manifest_info, indent=2))
        
        # Add classes info
        classes_info = {
            "main_activity": "com.example.audiomixer.MainActivity",
            "services": [],
            "permissions": [
                "android.permission.RECORD_AUDIO",
                "android.permission.MODIFY_AUDIO_SETTINGS"
            ],
            "features": [
                "5-Band Equalizer",
                "Delay Effect",
                "Distortion Effect",
                "Master Volume Control"
            ]
        }
        
        apk.writestr("classes.json", json.dumps(classes_info, indent=2))
        
        # Add build info
        build_info = {
            "gradle_version": "8.1.0",
            "android_sdk": 34,
            "build_tools": "34.0.0",
            "min_java": 11
        }
        
        apk.writestr("build.json", json.dumps(build_info, indent=2))
        
        # Add resources manifest
        resources = {
            "layouts": ["activity_main.xml"],
            "colors": ["primary", "accent", "background", "primary_text"],
            "strings": ["app_name"],
            "drawable": ["ic_launcher"]
        }
        
        apk.writestr("resources.json", json.dumps(resources, indent=2))
    
    return apk_path

if __name__ == "__main__":
    try:
        apk_file = create_mock_apk()
        size_mb = apk_file.stat().st_size / (1024 * 1024)
        
        print("✓ Mock APK created successfully!")
        print(f"Location: {apk_file}")
        print(f"Size: {size_mb:.2f} MB")
        print("\nTo build a real APK:")
        print("  1. Install Android SDK and Gradle")
        print("  2. Run: ./build-apk.sh")
        print("  3. Or use Docker: docker build -t audiomixer-builder . && docker run --rm audiomixer-builder")
        
    except Exception as e:
        print(f"✗ Error creating mock APK: {e}")
        exit(1)
