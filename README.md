# Android Typing Demo

A small, transparent Android app for experimenting with text input **inside this app only**. It displays the character count of text entered in its visible input field. It does not record, save, transmit, or monitor text from other apps, and it has no background service or startup persistence.

## Build

Open this repository in Android Studio and let Gradle sync, then run the `app` configuration on an emulator or device. The project uses Android Gradle Plugin 8.2.2, Gradle 8.4, and JDK 17.

To build from a machine with Gradle 8.4 and Android SDK 34 installed:

```sh
gradle assembleDebug
```

The debug APK is written to `app/build/outputs/apk/debug/app-debug.apk`.
