# NutriAI Tracker

An Android fitness and nutrition tracking application built with **Jetpack Compose**, **Clean Architecture**, **MVVM**, **Hilt**, **Room**, and **Retrofit** powered by the **Gemini REST API**. Users can describe a meal in natural language, automatically estimate calories and macronutrients (protein, carbs, and fat), and persist daily logs reactively.

## Features

- **AI-Powered Meal Analysis**: Converts plain-text meal descriptions into structured nutrition data (`calories`, `protein`, `carbs`, `fat`) via Gemini `generateContent`.
- **Reactive Local Storage**: Persists meals using **Room** and streams updates to the UI via Kotlin `Flow` and `StateFlow`.
- **Daily Calorie Summary**: Calculates total logged calories and displays macro pills per meal card.
- **Graceful Error & Loading States**: Handles network, API, and parsing failures cleanly through `Result` and UI error state without crashing.
- **Secure API Key Configuration**: Injects `GEMINI_API_KEY` at build time from `local.properties` via `BuildConfig`.

## Architecture

The project follows **Clean Architecture** paired with **MVVM** to keep business logic and UI independent of network and database details:

- **Presentation (`presentation/`)**: Jetpack Compose UI (`HomeScreen`) and `HomeViewModel` managing UI state (`StateFlow`), user input, loading indicators, and error messages.
- **Domain (`domain/`)**: Pure business models (`Meal`), repository contracts (`MealRepository`), and use cases (`AnalyzeMealUseCase`, meal CRUD use cases).
- **Data (`data/`)**:
  - **Local**: Room database, DAO, `MealEntity`, and domain/entity mappers.
  - **Remote**: Retrofit `GeminiApiService`, OkHttp client with logging and timeouts, and request/response DTOs (`GeminiRequest`, `GeminiResponse`, `AnalyzedMealDto`).
  - **Repository Implementation**: Coordinates remote AI analysis and local Room persistence.
- **DI (`di/`)**: Hilt modules (`NetworkModule`, `RepositoryModule`, database module) providing singletons and interface bindings.

## Tech Stack

- **Language & Async**: Kotlin, Coroutines, `Flow` / `StateFlow`
- **UI**: Jetpack Compose, Material 3
- **Architecture & DI**: Clean Architecture, MVVM, Hilt
- **Local Persistence**: Room Database
- **Networking & Serialization**: Retrofit 2, OkHttp (`HttpLoggingInterceptor`), Gson
- **AI**: Google Gemini REST API (`generateContent`)

## Setup & Installation

1. **Clone the repository**
   ```bash
   git clone <your-repo-url>
   cd NutriAI_Tracker
   ```

2. **Add your Gemini API key**
   Create or open `local.properties` in the project root and add:
   ```properties
   GEMINI_API_KEY=your_actual_gemini_api_key
   ```

3. **Build & Run**
   - Open the project in **Android Studio**.
   - Sync Gradle and run the app on an emulator or physical device (requires `INTERNET` permission).

## Architectural & Debugging Notes

- **DTO vs. Domain Separation**: Gemini API responses (`GeminiResponse` / `AnalyzedMealDto`) are mapped to the domain `Meal` model so API schema changes do not leak into the UI or domain layer.
- **Model Compatibility**: The `generateContent` REST endpoint expects a text-capable model rather than live WebSocket-only or audio/TTS-specific models.
- **Safe Error Propagation**: Failures during network calls or JSON parsing are returned as `Result.failure(...)` and surfaced to the UI via `StateFlow` so users can dismiss and retry cleanly.
