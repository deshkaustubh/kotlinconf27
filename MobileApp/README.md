# Ganesh — A Daily Devotional Companion

[![Watch the video](https://img.youtube.com/vi/eEKyC1rA3LM/maxresdefault.jpg)](https://www.youtube.com/watch?v=eEKyC1rA3LM)

Ganesh is a devotional companion for anyone who wants to bring Ganpati worship into their day. It brings guided pooja, aartis, mantras, prayers, and stories of the Ashtavinayak temples together in one welcoming app.

Created for the **KotlinConf 2027 KMP Student Contest**, Ganesh runs on Android, Desktop, and Web, with an iOS target as well.

## What you can explore

- **Home** — Begin with a Ganpati greeting and explore the Ashtavinayak temples through images and stories.
- **Guided Pooja** — Follow the instructions step by step, move at your own pace, and complete or restart your practice.
- **Aarti and Mantra Library** — Browse devotional texts, search by title or category, and tap a prayer card to mark or unmark it as a favorite.
- **A devotional experience** — Warm colors and Ganpati-inspired artwork create a calm space for worship.

The included content is available without signing in or connecting to an online service. The prayer library currently provides text, not audio playback.


## Requirements

- JDK 17 or newer
- Android Studio and Android SDK to run Android
- macOS and Xcode to run iOS
- A modern browser with WebAssembly support to run Web

## Getting started

Clone and open the project, then run the target you want.

### 1) Android

- Build and install debug APK on a connected device or emulator:

```powershell
./gradlew :composeApp:installDebug ; adb shell am start -n tech.kaustubhdeshpande.quoteskmp/tech.kaustubhdeshpande.quoteskmp.MainActivity
```

- Alternatively, from Android Studio: Run the `composeApp` configuration (MainActivity).

### 2) Desktop (JVM)

Run the Desktop app with Compose for Desktop:

```powershell
./gradlew :composeApp:run
```

You can also build native installers (MSI/Deb/DMG) defined under `compose.desktop`:

```powershell
./gradlew :composeApp:packageDistributionForCurrentOS
```

### 3) Web (JavaScript)

Start the browser target (Compose for Web JS):

```powershell
./gradlew :composeApp:jsBrowserDevelopmentRun
```

This will start a dev server and open your default browser. If it doesn’t open automatically, check the terminal URL.

### 4) WebAssembly (Wasm JS, experimental)

Run the experimental Wasm target:

```powershell
./gradlew :composeApp:wasmJsBrowserDevelopmentRun
```

Note: Wasm Compose is evolving; some features may be limited.

## Try the Main Experience

1. Launch the app and continue through the welcome screen to **Home**.
2. Browse the Ashtavinayak temple images and stories.
3. Open **Pooja** and work through the guided instructions. Try going back a step, completing the pooja, and starting again.
4. Open **Aartis**, search for a title or a category such as “Mantra,” and tap a prayer card to toggle its favorite state.

## Built With

- Kotlin Multiplatform
- Compose Multiplatform
- Shared app experience for Android, iOS, JVM Desktop, and WebAssembly

## Contact

- **Email:** [contact.deshkaustubh@gmail.com](mailto:contact.deshkaustubh@gmail.com)
- **LinkedIn:** [Kaustubh Deshpande](https://www.linkedin.com/in/deshkaustubh/)
- **GitHub:** [Kaustubh Deshpande](https://github.com/deshkaustubh)