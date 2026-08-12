# Baby — Android AI Assistant

Baby is a native Kotlin + Jetpack Compose foundation for a voice-first AI assistant.

## Current foundation

- Kotlin + Jetpack Compose
- Android VoiceInteractionService integration
- AccessibilityService integration
- App discovery/opening
- Flashlight controller
- Dialer controller
- Room memory database
- Personality system
- Futuristic holographic UI
- Foreground voice-session service
- Tool architecture ready for LLM integration

## Important platform limits

Baby cannot bypass Android security, grant itself permissions, silently become the default assistant, or obtain unrestricted filesystem/device control. The user must explicitly grant supported permissions and select Baby as the assistant where supported.

The wake-word engine is intentionally provider-agnostic. A production deployment should attach a local wake-word SDK/model and keep the hotword detection on-device.

## Build

Use JDK 17 and Gradle wrapper:

```bash
./gradlew assembleDebug
```

APK output:

`app/build/outputs/apk/debug/app-debug.apk`

## Configure AI

The Android client should call your own backend rather than embedding provider API keys in the APK. Add your backend URL and authentication through a secure configuration layer before production deployment.

## GitHub Actions

The repository is ready for a standard Android debug APK workflow. Add `.github/workflows/android.yml` if you want CI builds.
