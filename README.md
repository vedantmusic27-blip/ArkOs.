# ArkOS — Liquid Glass Android Launcher

An Android Studio starter project for an iOS-inspired ArkOS home-screen experience. It is a launcher app, not a replacement operating system or iOS emulator.

## Features in this starter
- Home screen with ArkOS branding, glass-inspired panels and app shortcuts
- App drawer listing launchable apps installed on the phone
- Tap app icons to launch apps
- Long-press app icons for Android's app info page
- Wallpaper-style gradient background and translucent UI
- Android 11+ baseline; responsive native layouts

## Build
1. Install Android Studio (Giraffe or newer) and Android SDK.
2. Open this folder in Android Studio.
3. Let Gradle sync.
4. Build > Build Bundle(s) / APK(s) > Build APK(s).
5. Install the generated APK on your phone.

## Notes
- This project uses a simple native Activity and Android's package manager. It does not modify system partitions, unlock the bootloader, or remove Android.
- The visual style is inspired by translucent glass UI; it does not copy Apple system assets or proprietary code.
- Android Studio/Gradle may need internet access for first-time dependency resolution.
