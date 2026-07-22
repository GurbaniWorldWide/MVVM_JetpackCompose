# 📜 Quotes — MVVM Jetpack Compose

A simple, clean Android app that shows random inspirational quotes and lets you save favorites — built to demonstrate the **MVVM (Model-View-ViewModel)** architecture pattern with **Jetpack Compose** and **Kotlin**.

## ✨ Features

- Show a random quote with author
- "Next Quote" to fetch another random quote
- Mark/unmark a quote as favorite
- Dedicated Favorites screen listing all saved quotes
- Bottom navigation between Quote and Favorites screens
- Material 3 theming with dynamic color (Android 12+) and light/dark support

## 🛠️ Tech Stack

| Category         | Choice                                   |
|-------------------|-------------------------------------------|
| Language          | Kotlin                                    |
| UI Toolkit        | Jetpack Compose (Material 3)              |
| Architecture      | MVVM                                      |
| State management  | `StateFlow` + `collectAsState()`          |
| DI                | Manual (singleton `object` repository)    |
| Build system      | Gradle (Kotlin DSL) + Version Catalog     |
| Min SDK / Target  | 24 / 36                                   |

No third-party libraries beyond AndroidX — the data is an in-memory list, so there's no networking or persistence dependency to configure.

## 🏗️ Architecture — Why MVVM

The app is split into three layers, each with a single responsibility, so UI, state, and data can change independently:

```mermaid
flowchart LR
    subgraph View["View (Compose UI)"]
        A[QuotesApp] --> B[QuoteScreen]
        A --> C[FavoritesScreen]
        B --> D[QuoteCard]
        C --> D
    end
    subgraph ViewModel["ViewModel"]
        E[QuoteViewModel]
    end
    subgraph Model["Model / Data"]
        F[QuoteRepository]
        G[Quote]
    end

    View -- "observes StateFlow<QuoteUiState>" --> ViewModel
    View -- "user actions: nextQuote(), toggleFavorite()" --> ViewModel
    ViewModel -- "reads" --> Model
```

- **Model** (`data/`) — plain data (`Quote`) and where it comes from (`QuoteRepository`). Knows nothing about UI or ViewModel.
- **ViewModel** (`viewmodel/`) — holds UI state in a `StateFlow<QuoteUiState>` and exposes intent functions (`nextQuote()`, `toggleFavorite()`). Survives configuration changes; has zero Compose/Android UI imports.
- **View** (`ui/`) — stateless composables that render whatever state they're given and forward user actions back up. No business logic lives here.

This one-way data flow (state down, events up) keeps each Composable easy to preview and test in isolation, and keeps the ViewModel unit-testable without touching Android UI classes at all.

## 📁 Project Structure

```
app/src/main/java/mvvm/jetpack/
├── MainActivity.kt              # Entry point, hosts QuotesApp() in a Theme + Surface
│
├── data/                        # Model layer
│   ├── Quote.kt                 # data class Quote(id, text, author)
│   └── QuoteRepository.kt       # In-memory quote list + getRandomQuote()/getAllQuotes()
│
├── viewmodel/                   # ViewModel layer
│   ├── QuoteUiState.kt          # Immutable UI state (currentQuote, favorites)
│   └── QuoteViewModel.kt        # Exposes StateFlow<QuoteUiState>, nextQuote(), toggleFavorite()
│
└── ui/                          # View layer (Jetpack Compose)
    ├── QuotesApp.kt             # Root composable: bottom nav + screen switching
    ├── components/
    │   └── QuoteCard.kt         # Reusable quote card (text + author)
    ├── screens/
    │   ├── QuoteScreen.kt       # Random quote + Next/Favorite actions
    │   └── FavoritesScreen.kt   # List of saved favorite quotes
    └── theme/
        ├── Color.kt             # Material 3 color palette
        ├── Type.kt              # Typography
        └── Theme.kt             # MVVM_JetpackComposeTheme (light/dark/dynamic)
```

## 🔄 Data Flow

1. `QuoteViewModel` is created via the Compose `viewModel()` helper and initializes its `StateFlow` with a random quote from `QuoteRepository`.
2. `QuotesApp` collects that `StateFlow` with `collectAsState()` and passes the current state down to `QuoteScreen` / `FavoritesScreen`.
3. User taps "Next Quote" → `QuoteScreen` calls `viewModel.nextQuote()` → the ViewModel updates the `StateFlow` → Compose recomposes automatically.
4. User taps the heart icon → `viewModel.toggleFavorite(quote)` adds/removes the quote from the favorites list in the same immutable state object.

## 🚀 Getting Started

### Prerequisites
- Android Studio (Ladybug or newer recommended)
- JDK 11+
- Android SDK, `compileSdk 36`

### Run it
```bash
git clone https://github.com/<your-username>/<your-repo>.git
cd <your-repo>
```
Open the project in Android Studio, let Gradle sync, then run the `app` configuration on an emulator or device (min SDK 24).

Or from the command line:
```bash
./gradlew assembleDebug
```

## 🗺️ Possible Next Steps

- Persist favorites with Room or DataStore so they survive app restarts
- Pull quotes from a remote API (e.g. Retrofit) instead of the hardcoded list
- Add a "share quote" action
- Unit tests for `QuoteViewModel` and UI tests for the Compose screens

## 📄 License

This project is open source — add a license of your choice (e.g. MIT) before publishing if you want to make reuse terms explicit.
