FROM ubuntu:24.04

# Install base tools
RUN apt-get update && apt-get install -y \
    wget \
    unzip \
    openjdk-11-jdk \
    git \
    && rm -rf /var/lib/apt/lists/*

# Install Android SDK
ENV ANDROID_HOME=/opt/android-sdk
ENV PATH=${ANDROID_HOME}/cmdline-tools/latest/bin:${ANDROID_HOME}/build-tools/34.0.0:${ANDROID_HOME}/emulator:$PATH

RUN mkdir -p ${ANDROID_HOME} && \
    wget -q https://dl.google.com/android/repository/commandlinetools-linux-10406996_latest.zip -O /tmp/cmdtools.zip && \
    unzip -q /tmp/cmdtools.zip -d ${ANDROID_HOME}/cmdline-tools && \
    mv ${ANDROID_HOME}/cmdline-tools/cmdline-tools ${ANDROID_HOME}/cmdline-tools/latest && \
    rm /tmp/cmdtools.zip

# Accept Android SDK licenses and install components
RUN yes | sdkmanager --sdk_root=${ANDROID_HOME} --licenses
RUN sdkmanager --sdk_root=${ANDROID_HOME} \
    "platforms;android-34" \
    "build-tools;34.0.0" \
    "tools"

# Set working directory
WORKDIR /app

# Copy project
COPY . .

# Build APK
RUN ./gradlew assembleRelease

# Output APK path
CMD ["bash", "-c", "echo 'APK built at: app/build/outputs/apk/release/app-release.apk'"]
