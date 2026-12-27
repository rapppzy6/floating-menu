# VRO Chess Bubble 0.1

A minimal Android Studio starter for a draggable floating bubble and expandable status panel.

## Scope
- Implements Android overlay permission flow.
- Starts a foreground service with a persistent notification.
- Provides a draggable round bubble and tap-to-open status panel.
- Does **not** capture the screen, inspect hidden game state, automate input, or provide live move recommendations.
- Intended as a UI shell for accessibility-oriented controls and post-game review workflows.

## Build
1. Open this folder in Android Studio (recent version with Android Gradle Plugin 8.7.3 support).
2. Allow Gradle sync to complete.
3. Build > Build Bundle(s) / APK(s) > Build APK(s).
4. Install on a test Android device.
5. Open the app, grant "Display over other apps", then start the bubble.
6. Stop it from the app's Stop button or Android Settings > Apps > VRO Chess Bubble > Force stop.

## Compatibility
- minSdk 26 (Android 8.0)
- compileSdk 35
- Kotlin 2.0.21

Android may require notification permission depending on OS version and device policy. The app does not request it at runtime in this starter; if notifications are blocked, foreground-service behavior can vary by Android version/vendor.

## Build APK without Android Studio (using an Android phone)

This project includes a GitHub Actions cloud-build workflow.

1. In your phone browser, sign in to GitHub and create a new empty repository.
2. Upload the **contents** of this ZIP to the repository (including the hidden `.github` folder; if the mobile upload page hides it, use GitHub's web editor to create `.github/workflows/android-apk.yml` from the included file).
3. Open the repository's **Actions** tab.
4. Select **Build Android APK**, then tap **Run workflow** (or wait for the push build).
5. Open the completed workflow run, scroll to **Artifacts**, and download `VRO-Chess-Bubble-debug`.
6. Extract the artifact ZIP and tap `app-debug.apk` to install. Android may ask you to allow installs from that browser/file manager.

The cloud workflow compiles the project; it does not mean the app has been tested on your device. This v0.1 APK is only the draggable bubble UI shell, not live chess recognition or tracking.
