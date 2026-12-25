# AetherOS architecture

## Product direction
Aether is an Android shell/experience, not a replacement kernel or standalone mobile OS. Android continues to manage hardware, apps, telephony, and security.

## Modules
- Android app: Kotlin + Jetpack Compose UI and platform APIs.
- Rust core: deterministic, platform-independent logic.
- Control Center: custom in-app quick controls first; real system integration later.
- Settings hub: Aether preferences plus deep links to Android settings where necessary.
- Launcher: planned HOME-role app module.

## Constraints
A normal app cannot replace Android's privileged notification shade or all system Settings screens. Features requiring special access must request it transparently and only use it for their intended purpose.

## Milestones
1. Visual app shell and navigation.
2. Real battery/device information through public Android APIs.
3. Settings persistence and theming.
4. Launcher/home-screen replacement.
5. Evaluate notification and deeper system integration per device.
6. Connect Rust core to Android using JNI or UniFFI.
