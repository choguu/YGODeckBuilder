# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Commands

```bash
# Build
./gradlew assembleDebug         # Build debug APK
./gradlew assembleRelease       # Build release APK

# Install & run
./gradlew installDebug          # Install debug build on connected device

# Test
./gradlew testDebugUnitTest                # Unit tests (debug)
./gradlew connectedDebugAndroidTest        # Instrumentation tests (requires device/emulator)

# Lint
./gradlew lintDebug             # Run lint on debug variant
./gradlew lintFix               # Run lint and auto-apply safe fixes

# Clean
./gradlew clean
```

## Architecture

This is a single-activity Android app built with **Jetpack Compose + Material 3**, **Hilt** for DI, and **Room** for local persistence. It follows clean architecture with clear separation between data, domain (use cases), and UI layers.

### Module layout (all under `app/src/main/`)

| Package | Responsibility |
|---|---|
| `cardinfo` | Card data — fetches from YGOProDeck API via Retrofit, caches in Room |
| `deckinfo` | Deck CRUD, deck code serialization/export, Room-backed |
| `matchinfo` | Match history tracking, Room-backed |
| `ai` | OpenAI and Firebase Vertex AI integrations (image generation, card recommendations) |
| `ui` | All Compose screens and reusable components |
| `navigation` | `NavigationManager` + `AppNavigation` composable; screen route definitions |
| `repository` | Cross-cutting repos: `UserCardsRepository`, `SettingsRepository` (DataStore), `DuelSettingsRepository` |
| `datastore` | DataStore preference wrappers |
| `inject` | Hilt `@Module` classes that wire everything together |
| `helpers`, `image`, `uri` | Utility functions |

### Data flow

```
Remote API (Retrofit/Ktor)
    └─> *RemoteRepository
            └─> *DatabaseRepository (Room)
                    └─> UseCase
                            └─> ViewModel
                                    └─> Compose Screen
```

DataStore is used for user preferences (settings, duel settings).

### Key tech

- **DI**: Hilt 2.52 — all ViewModels, repositories, and use cases are injected
- **Database**: Room 2.6.1 — three databases: `CardInfoDatabase`, `DeckInfoDatabase`, `MatchInfoDatabase`
- **Networking**: Retrofit 2.9.0 (card data), Ktor 2.3.11 (AI endpoints)
- **Image loading**: Coil 2.4.0
- **AI**: Firebase Vertex AI 16.5.0 + OpenAI API via Ktor
- **OCR**: ML Kit Text Recognition 18.0.0

### Navigation

Screens are defined as sealed objects in the `navigation` module. `NavigationManager` is a Hilt singleton; screens observe it via a `SharedFlow` to react to navigation events. `AppNavigation` composable sets up the `NavHost`.

### Build config

Dependency versions are centralized in `gradle/libs.versions.toml`. The app targets SDK 34 with minSdk 24. Java 17 toolchain is required — set via `JAVA_HOME` pointing to JDK 17 (`/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home` on this machine).
