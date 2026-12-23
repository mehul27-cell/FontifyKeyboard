# Fontify Keyboard — Android Studio starter

This is a starter Android Input Method Editor (IME) project. It provides a launcher/settings screen and a working basic keyboard service with letter keys, delete, enter, space, emoji toggle, English/Hindi layout toggle, and a simple suggestion strip.

## Build
1. Install Android Studio (current stable) and Android SDK Platform 35.
2. Open this folder in Android Studio.
3. Let Gradle sync.
4. Choose **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
5. Install the generated debug APK on your Android device.
6. Open Fontify Keyboard, tap Enable, then select it from the keyboard picker.

## Important limitations
This is an initial MVP source project, not the fully featured product specification. Advanced autocorrect, real predictive language models, swipe typing, voice input, sticker/GIF search, broad language layouts, floating/resizable mode, and production account/cloud sync are not implemented yet. The suggestion strip currently uses basic sample suggestions.

Firebase login and cloud backup require a Firebase project, `google-services.json`, authentication configuration, database rules, and secure sync implementation. Do not collect or upload typed text as part of cloud backup. A production keyboard should avoid learning or storing password/payment fields and clearly disclose any data collection.

## Project
- Kotlin + Android InputMethodService
- Minimum Android version: 6.0 (API 23)
- App name: Fontify Keyboard
