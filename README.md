# Ganesh — A Daily Devotional Companion

[![Watch the video](https://img.youtube.com/vi/eEKyC1rA3LM/maxresdefault.jpg)](https://www.youtube.com/watch?v=eEKyC1rA3LM)

Ganesh is a devotional companion for anyone who wants to bring Ganpati worship into their day. It gathers a guided pooja, familiar aartis and mantras, and stories of the Ashtavinayak temples in one calm, welcoming app.

Created specifically for the **KotlinConf 2027 KMP Student Contest**, Ganesh uses Kotlin Multiplatform and Compose Multiplatform to bring the shared experience to Android, Desktop, and Web, with an iOS target as well.

## What you can do

- **Start with Today** — Begin with a Ganpati greeting and discover the Ashtavinayak temples through images and stories.
- **Follow a guided pooja** — Read each step, move forward or back at your own pace, then complete or restart the practice.
- **Explore aarti and mantra** — Browse devotional texts, search by title or category, and tap a prayer card to mark or unmark it as a favorite.
- **Enjoy a devotional experience** — Warm colors and Ganpati-inspired artwork make the app feel like a focused space for worship.

The included content is available without signing in or connecting to an online service. The prayer library currently contains text; it does not include audio playback.

## Run the app

### Requirements

- JDK 17 or newer
- Android Studio and Android SDK for Android
- macOS and Xcode for iOS
- A modern browser with WebAssembly support for Web

Clone the repository and open its `MobileApp` folder in Android Studio:

```shell
git clone https://github.com/deshkaustubh/kotlinconf27.git
cd kotlinconf27/MobileApp
```

For command-line builds, set `sdk.dir` in `MobileApp/local.properties` to your Android SDK location. This local machine configuration should not be committed.

Use the Gradle wrapper commands below from the `MobileApp` directory. On Windows PowerShell, use `.\gradlew.bat`; on macOS or Linux, use `./gradlew`.

### Android

Connect an Android device with USB debugging enabled or start an emulator. In Android Studio, select the `androidApp` run configuration and press **Run**.

Or install the debug app from a terminal:

```powershell
.\gradlew.bat :androidApp:installDebug
```

```shell
./gradlew :androidApp:installDebug
```

To build the APK without installing it, run `:androidApp:assembleDebug`. The APK is created at `androidApp/build/outputs/apk/debug/androidApp-debug.apk`.

### Desktop (JVM)

Run the app in a desktop window:

```powershell
.\gradlew.bat :desktopApp:run
```

```shell
./gradlew :desktopApp:run
```

Close the app window to stop the run task.

### Web (Wasm)

Start the local development server:

```powershell
.\gradlew.bat :webApp:wasmJsBrowserDevelopmentRun
```

```shell
./gradlew :webApp:wasmJsBrowserDevelopmentRun
```

Open the local URL printed by Gradle in a WebAssembly-capable browser. Press **Ctrl+C** in the terminal to stop the server.

### iOS

iOS requires macOS and Xcode. Open `MobileApp/iosApp/iosApp.xcodeproj`, select an iPhone simulator or connected device, and press **Run**.

## Try the main experience

1. Launch the app and continue through the welcome screen to **Today**.
2. Browse the Ashtavinayak temple images and stories on **Today**.
3. Open **Pooja** and work through the guided instructions. Try moving to a previous step, completing the pooja, and starting again.
4. Open **Aartis**, search for a title or a category such as “Mantra,” and tap a prayer card to toggle its favorite state.

## Built with

- Kotlin Multiplatform
- Compose Multiplatform
- Shared Kotlin app experience across Android, iOS, JVM Desktop, and WebAssembly

## Contest submission

Ganesh is one original application project, not a template, “Hello World” app, or library. It is submitted through this repository:

[github.com/deshkaustubh/kotlinconf27](https://github.com/deshkaustubh/kotlinconf27)
