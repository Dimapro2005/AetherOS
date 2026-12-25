# AetherOS

A custom Android experience prototype. Android remains the underlying OS; Aether builds its own launcher/control-center/settings experience.

## Stack
- Kotlin + Jetpack Compose: Android UI and platform integration.
- Rust: platform-independent core logic (JNI integration is a later milestone).
- GitHub: source control and project history.

## Current milestone
A standalone app prototype with a custom home screen, Control Center, and Settings hub. Quick toggles are currently demo state; they do not yet change Android system settings.

## Important limitation
A regular Android app cannot replace the privileged system notification shade or every Settings screen. Deeper integration depends on Android roles, explicit permissions, device-owner provisioning, or a custom system build. Aether will use supported APIs and clearly disclose required permissions.

## Build
Open the repository in Android Studio and run the `app` configuration on an Android 8.0+ device (API 26+). Android SDK 35 and JDK 17 are required.
