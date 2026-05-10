# Finance Tracker - Project Context

This is a modern Android application built with Kotlin and Jetpack Compose. It aims to provide a platform for tracking personal finances while serving as a learning project for Android development.

## Project Roadmap (Based on FinanceFlow_PRD.md)

The project follows an incremental development strategy, adding one core concept at a time.

1.  **PHASE 1 — Basic Compose UI + State:** Single screen, `remember`, `mutableStateOf`. (Current Phase)
2.  **PHASE 2 — ViewModel + Lifecycle:** Moving state to ViewModel, handling configuration changes.
3.  **PHASE 3 — Navigation:** Adding multiple screens (Home, Add Transaction, Statistics).
4.  **PHASE 4 — Coroutines:** Asynchronous operations, `viewModelScope`.
5.  **PHASE 5 — Flow:** Reactive UI updates using Flow.
6.  **PHASE 6 — Room Database:** Persistent storage for transactions.
7.  **PHASE 7 — Repository Pattern:** Clean architecture layer between VM and Data.
8.  **PHASE 8 — Retrofit Networking:** Currency exchange rates from an API.
9.  **PHASE 9 — DataStore:** Simple settings storage (dark mode, currency).
10. **PHASE 10 — Dependency Injection (Manual):** Understanding DI principles.
11. **PHASE 11 — Hilt Dependency Injection:** Automating DI with Hilt.
12. **PHASE 12 — WorkManager:** Background tasks and notifications.

## Project Overview

*   **Primary Language:** Kotlin
*   **UI Framework:** Jetpack Compose (Material 3)
*   **Build System:** Gradle (Kotlin DSL)
*   **Architecture:** Follows modern Android development practices (likely MVVM as it progresses).
*   **Min SDK:** 24
*   **Target SDK:** 36

## Building and Running

The project uses the Gradle wrapper for all build and lifecycle tasks.

*   **Build Project:** `./gradlew assembleDebug`
*   **Run Unit Tests:** `./gradlew test`
*   **Run Instrumented Tests:** `./gradlew connectedAndroidTest`
*   **Install on Device:** `./gradlew installDebug`
*   **Clean Build:** `./gradlew clean`

## Project Structure

*   `app/`: Main application module.
    *   `src/main/java/com/example/financetracker/`: Kotlin source code.
        *   `MainActivity.kt`: Entry point of the application.
        *   `ui/theme/`: Jetpack Compose theme configuration (Color, Type, Theme).
    *   `src/main/res/`: Android resources (drawables, mipmaps, values).
*   `gradle/libs.versions.toml`: Centralized dependency management using Version Catalogs.
*   `build.gradle.kts` & `settings.gradle.kts`: Gradle build configuration files.

## Development Conventions

*   **Coding Style:** Adheres to standard Kotlin coding conventions. Use trailing commas where applicable.
*   **UI Development:** Exclusively uses Jetpack Compose for UI. Prefer Material 3 components.
*   **Dependency Management:** All dependencies should be declared in `gradle/libs.versions.toml` and referenced in module-level `build.gradle.kts` files.
*   **Testing:** 
    *   Place unit tests in `app/src/test/`.
    *   Place instrumented (UI) tests in `app/src/androidTest/`.

## Key Technologies

*   **Jetpack Compose:** For building native UI.
*   **Material 3:** Design system implementation.
*   **Kotlin Coroutines:** For asynchronous programming (to be implemented).
*   **AndroidX Libraries:** Core-KTX, Activity-Compose, Lifecycle-Runtime-KTX.
