# YouCode Android

Native Android client for YouCode — a Russian-first AI assistant.

## Current foundation
- Kotlin + Jetpack Compose, Material 3.
- Light lavender/white glass-inspired chat interface.
- Chat composer and animated model picker (provider availability is shown honestly).
- GitHub Actions builds a debug APK on every push and manual run.

## Build
Open this project in Android Studio (Giraffe or newer), sync Gradle, then run the `app` configuration.

Or use GitHub Actions: **Actions → Android APK → Run workflow**. The APK is uploaded as the `youcode-debug-apk` artifact.

## AI providers
The UI is only a client shell at this stage. A secure backend/provider integration is required before AI responses can be enabled. Never put provider API keys in the Android app.

## VK ID
VK ID sign-in is not falsely simulated. Configure the official VK ID Android SDK and application ID before enabling the sign-in gate. The app must not claim a user is verified until VK ID returns a valid authentication result.

## Roadmap
1. Secure VK ID authentication and account/session handling.
2. Backend API for chat and supported model providers.
3. Persistent chat history, attachments, project/file workflows.
4. Model capability discovery and provider-specific availability.
5. Release signing and Play-ready build pipeline.

## License
All rights reserved unless the repository owner adds a license.
