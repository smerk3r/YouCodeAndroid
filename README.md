# YouCode Android

Native Android client for YouCode — a Russian-first AI assistant.

## Install on Android
1. Download **YouCode-Android.apk** from the latest GitHub Release (or download the APK artifact from Actions).
2. Open the downloaded APK from the browser's download notification or the Downloads app.
3. Android will show its system installation confirmation. Approve it to install YouCode.
4. Open YouCode from the app drawer.

Android requires the user to confirm APK installation. An ordinary app or website cannot silently install an APK or force the installer to open. If Android asks, allow your browser or file manager to install unknown apps for this one installation.

## Build
Native Kotlin + Jetpack Compose, Material 3. Open in Android Studio (Giraffe or newer), sync Gradle, then run the `app` configuration.

- **Actions → Android APK** builds a debug APK on every push and manual run.
- Push a version tag such as `v0.1.0` to build an APK and attach it to a GitHub Release.
- **Actions → YouCode APK Release → Run workflow** builds an APK artifact manually.

## Current foundation
- Light lavender/white Glass-inspired chat interface.
- Chat composer and model picker UI.
- GitHub Actions APK build.

## Important implementation status
The current screen is a client foundation, not a fully connected AI service. Real model responses require a secure backend/provider integration. Never place provider API keys in the Android app. VK ID must be integrated and verified before the app can claim a user is authenticated.

## Roadmap
1. Secure VK ID authentication and account/session handling.
2. Backend API for chat and supported model providers.
3. Persistent chat history, attachments, project/file workflows.
4. Model capability discovery and provider-specific availability.
5. Release signing and Play-ready build pipeline.

## License
All rights reserved unless the repository owner adds a license.
