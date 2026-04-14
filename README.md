# YGO Deck Builder

A Yu-Gi-Oh! companion app for Android that lets you manage your physical card collection, build and export decks, track match history, and get AI-powered deck suggestions — all in one place.

---

## Features

### Card Collection
Browse the full YGOProDeck card database and build a personal collection. Cards can be added in three ways:
- **Take a photo** — point your camera at a physical card; ML Kit OCR reads the card name and looks it up automatically.
- **Search by name** — type-ahead search against the locally cached card database.
- **Pick from gallery** — select an existing photo and extract the card name from it.

Once added, cards can be filtered (by attribute, type, race, etc.) and sorted. Tapping a card opens a full-screen view with the card's stats, effect text, and quick links to check prices or see which decks it appears in.

### Deck Builder
Create decks with separate Main (up to 60), Extra (up to 15), and Side (up to 15) sections. Within a deck you can:
- Add cards from your collection or search the full database.
- Remove cards or move them between the Main and Side deck.
- Use **AI Autofill** to let the app suggest cards that complement what's already in the deck (powered by Firebase Vertex AI / OpenAI).
- Check the **estimated deck price** from three marketplaces: TCGPlayer, CoolStuffInc, and Cardmarket.
- **Export** the deck in a standard deck-code format for use with other tools.

### Duel Assistant
A full-screen LP tracker designed to be used flat on the table between two players. Each player's half of the screen shows their current Life Points with quick buttons to add or subtract common amounts (100, 200, 500, 1000, 2000, 4000) or enter a custom value. Shared controls in the centre handle:
- **Coin toss** — animated flip with result display.
- **Dice roll** — animated roll for a 6-sided die.
- **Game Over** — prompts to confirm and save the match result.

The screen stays on for the duration of a duel. Multiple themed backgrounds (Slifer, etc.) are available in settings.

### Match History
Log duel outcomes against specific decks. The history screen shows a timeline of matches with the decks used on both sides. Tapping a deck banner navigates directly to the deck preview.

### Card Appearances
From any card's detail view, see every deck in your collection that contains that card — useful when deciding whether to trade away a physical copy.

### Card Prices
View current market prices for any card across TCGPlayer, CoolStuffInc, and Cardmarket, fetched live from the YGOProDeck API.

---

## Technical Overview

### Stack

| Layer | Technology |
|---|---|
| Language | Kotlin 1.9 |
| UI | Jetpack Compose + Material 3 |
| DI | Hilt 2.52 |
| Local DB | Room 2.6.1 |
| Preferences | DataStore |
| Networking | Retrofit 2.9.0 (card data), Ktor 2.3.11 (AI) |
| Image loading | Coil 2.4.0 |
| OCR | ML Kit Text Recognition 18.0.0 |
| AI | Firebase Vertex AI 16.5.0 + OpenAI API |
| Min SDK | 24 (Android 7.0) |
| Target SDK | 34 |

### Architecture

Clean Architecture with three distinct layers:

**Data layer** — three Room databases (`CardInfoDatabase`, `DeckInfoDatabase`, `MatchInfoDatabase`) plus remote sources (YGOProDeck REST API via Retrofit, OpenAI/Vertex AI via Ktor). Repository implementations sit here and are hidden behind interfaces.

**Domain layer** — use cases are the single entry point for all business logic. Each use case is a single-responsibility `operator fun invoke(...)` class injected wherever needed.

**UI layer** — Jetpack Compose screens each receive a Hilt `ViewModel`. ViewModels hold a single `vmState` property (a sealed class with `Loading` / `Ready` variants) and expose event handler functions. Screens are stateless; they observe `vmState` and forward user events to the ViewModel.

### Navigation

Navigation is centralised in `NavigationManager`, a Hilt singleton that exposes a `SharedFlow<Destination>`. All navigation calls go through it (`navigateTo`, `navigateBack`). `AppNavigation` (the root composable) sets up the `NavHost` and collects the flow to drive the `NavController`. Screen destinations are sealed objects/classes defined in the `navigation` module.

### AI Autofill pipeline

1. User triggers autofill on a deck.
2. `GenerateRemainingCardsForCardsUseCase` sends the current deck contents to the configured AI backend (Vertex AI or OpenAI).
3. The backend returns a list of card names as a streaming response.
4. Each name is resolved against the local Room database to a full `CardData` object (`SuggestionEvent.CardResolved`).
5. Resolved cards are buffered and, on completion, bulk-added to the deck via `AddCardsToDeckUseCase`.
6. Generation time is averaged across sessions so the UI can show an accurate progress estimate next time.

### Card OCR pipeline

1. User takes or selects a photo.
2. `GetTextFromImageUseCase` passes the bitmap to ML Kit Text Recognition.
3. Recognised text is filtered for likely card names via `GetCardNamesFromImageUseCase`.
4. Candidates are matched against the locally cached card-name list to find the best match.
5. The matched card is fetched from the local database and displayed for confirmation before being added to the collection.

### Build

Dependencies are managed centrally in `gradle/libs.versions.toml`. Java 17 toolchain is required.

```bash
./gradlew assembleDebug     # build
./gradlew installDebug      # deploy to device
./gradlew testDebugUnitTest # unit tests
./gradlew lintDebug         # lint
```
