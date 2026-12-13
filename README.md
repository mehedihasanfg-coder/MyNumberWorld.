# My Number World (Google TV)

A simple native Android TV number-learning game for ages 4+, controlled with the TV remote.

## Included
- 1–50 in a 10-column, 5-row grid.
- D-pad navigation and OK/Center to select a number.
- Android Text-to-Speech pronunciation.
- English/Bangla language toggle (Bangla voice depends on the TV's installed TTS voice).
- Large colourful tiles and focus highlighting.
- No internet connection, account, ads, or API key required.

## Build the APK
This folder is an Android Studio project (not a precompiled APK).

1. Install Android Studio on a computer.
2. Open this `MyNumberWorld` folder in Android Studio.
3. Allow Gradle sync and install the Android SDK Platform 35 if prompted.
4. Choose **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
5. Android Studio creates the APK under `app/build/outputs/apk/debug/`.

## Install on Google TV
Transfer the APK to the TV (for example, using a USB drive or a trusted file-transfer app), open it with a file manager, and allow installation from that source if Android asks. Menu names vary by TV model.

## Voice notes
English pronunciation is selected by default. Use the top-right language button to switch to Bangla. Bangla speech is available only if the TV's text-to-speech engine includes a Bengali voice. If it does not, install/enable a Bengali speech voice in the TV's accessibility or text-to-speech settings.

## Compatibility
Designed for landscape Android TV and remote navigation. Some Google TV devices may hide non-store-installed apps from the home screen; the app can still be launched from the device's Apps/settings area or a launcher that lists installed apps.
