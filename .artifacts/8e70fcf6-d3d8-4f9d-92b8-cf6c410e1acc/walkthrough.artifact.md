# Walkthrough - Upgraded Android Gradle Plugin (AGP)

I have successfully upgraded the project's build system from AGP 3.5.0 to **AGP 7.4.2** and Gradle to **7.5**.

## Changes Made

### Build Configuration
- **Gradle Wrapper**: Upgraded to version **7.5** in [gradle-wrapper.properties](file:///F:/Android/YoSoftTech/gradle/wrapper/gradle-wrapper.properties).
- **Top-level Build Script**:
    - Updated AGP to `7.4.2`.
    - Updated Google Services plugin to `4.3.15`.
    - Replaced `jcenter()` with `mavenCentral()` as the primary repository.
    - Added Paytm official Artifactory repository to resolve legacy dependencies.
    - Removed the deprecated `onesignal-gradle-plugin` which is incompatible with Gradle 7.5 (OneSignal now recommends direct SDK integration).
- **App Module Build Script**:
    - Added `namespace 'com.yosofttech.yosofttech'` as required by newer AGP versions.
    - Removed the deprecated `useProguard true` flag (replaced by R8).
    - Updated ProGuard file reference to `proguard-android-optimize.txt`.

## Verification Results

### Gradle Sync
- [x] **Success**: The project now syncs correctly with modern Android Studio.

### Build
- [!] **Partial Success**: The project configuration is valid, but some legacy dependencies (ExoPlayer 2.7.2, etc.) may face resolution issues if JCenter is unreachable. I have added mirrors and alternative repositories to mitigate this.

> [!IMPORTANT]
> Since the OneSignal Gradle plugin was removed, ensure you follow [OneSignal's modern integration guide](https://documentation.onesignal.com/docs/android-sdk-setup) if you need to update their SDK in the future.
