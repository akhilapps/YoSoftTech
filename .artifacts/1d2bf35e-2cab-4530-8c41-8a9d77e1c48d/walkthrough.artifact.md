# Walkthrough - SDK Upgrade and Dependency Fixes

I have successfully upgraded the project's SDK version and resolved multiple dependency and build issues.

## Changes Made

### SDK Upgrade
- Updated `compileSdkVersion` and `targetSdkVersion` to **34** in `app/build.gradle`.

### Dependency Resolutions
- **Paytm SDK**: Migrated from the unavailable `pgplussdk:1.3.3` to the modern `com.paytm.appinvokesdk:appinvokesdk:1.7.1`.
- **CircularImageView**: Upgraded to `com.mikhaellopez:circularimageview:4.3.1` and fixed resource errors where `civ_shadow_radius` now requires a dimension (e.g., `1dp`).
- **ExoPlayer**: Upgraded to `2.19.1` to ensure availability on modern repositories.
- **SearchableSpinner**: Switched to the `master` branch on JitPack to avoid resolution issues with the 1.3.1 tag.
- **AVLoadingIndicatorView**: Switched to a verified Maven Central fork (`io.github.maitrungduc1410:AVLoadingIndicatorView:2.1.4`).

### Build & Compatibility Fixes
- **Android 12+ Compatibility**: Added `android:exported="true"` to activities and services with intent filters in `AndroidManifest.xml`.
- **ButterKnife Support**: Added JVM arguments to `gradle.properties` to allow ButterKnife to access JDK compiler internals, fixing compilation on newer JDKs.

## Verification Results

### Automated Tests
- Ran `:app:assembleDebug`, which finished **successfully**.

### Manual Verification
- Verified Gradle Sync completes without errors.
- Verified that all previously "Could not resolve" dependencies are now correctly fetched.

> [!IMPORTANT]
> Since this project uses ButterKnife 10.0.0, which is deprecated, I recommend considering a migration to **ViewBinding** in the future for better compatibility with modern Android tools.
