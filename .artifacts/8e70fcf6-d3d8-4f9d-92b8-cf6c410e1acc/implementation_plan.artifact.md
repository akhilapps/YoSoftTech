# Implementation Plan - Upgrade Android Gradle Plugin (AGP)

The project is currently using AGP 3.5.0, which is incompatible with modern Android Studio versions (minimum 7.1.0). This plan outlines the steps to upgrade AGP to 7.4.2 and Gradle to 7.5.

## Proposed Changes

### Build System

#### [MODIFY] [gradle-wrapper.properties](file:///F:/Android/YoSoftTech/gradle/wrapper/gradle-wrapper.properties)
- Upgrade `distributionUrl` to use Gradle 7.5.
  ```properties
  distributionUrl=https\://services.gradle.org/distributions/gradle-7.5-bin.zip
  ```

#### [MODIFY] [build.gradle (root)](file:///F:/Android/YoSoftTech/build.gradle)
- Update AGP version to `7.4.2`.
- Update `google-services` plugin version to `4.3.15`.
- Update `onesignal-gradle-plugin` to a modern version (e.g., `com.onesignal:onesignal-gradle-plugin:[0.12.9, 0.99.99]` -> `com.onesignal:onesignal-gradle-plugin:0.12.10` or higher).
- Replace `jcenter()` with `mavenCentral()` as `jcenter()` is deprecated and often fails in newer Gradle versions.
- Ensure `google()` repository is present.

#### [MODIFY] [build.gradle (app)](file:///F:/Android/YoSoftTech/app/build.gradle)
- Modernize plugin application syntax (optional but recommended).
- Ensure compatibility with AGP 7.4.2 (e.g., namespace might need to be explicitly defined).

## Verification Plan

### Automated Tests
- Run `./gradlew clean` to ensure build setup is valid.
- Run `./gradlew assembleDebug` to verify the app builds with the new AGP version.

### Manual Verification
- Sync the project in Android Studio to ensure the IDE recognizes the new configuration.
