# PRD — Android Finance Tracker App (Learning Project)

## Project Overview

**Project Name:** FinanceFlow  
**Platform:** Android  
**Tech Stack:** Kotlin + Jetpack Compose  
**Goal:** Учебное приложение для постепенного изучения Android development concepts через реальный проект.

Главная идея проекта — **добавлять технологии поэтапно**, чтобы видеть:
- как приложение работает ДО новой темы,
- что меняется ПОСЛЕ добавления,
- зачем вообще нужна каждая технология.

---

# Why This App Is Perfect For Learning

Финансовый трекер отлично подходит потому что в нем есть:

| Тема | Где используется |
|---|---|
| Lifecycle & State | формы расходов, экран статистики |
| Navigation | переход между экранами |
| ViewModel | хранение UI state |
| Coroutines | загрузка данных |
| Flow | live updates списка расходов |
| Retrofit | валюты / API курсов |
| Room | локальная база транзакций |
| DataStore | настройки приложения |
| Repository Pattern | объединение API + DB |
| Hilt DI | dependency injection |
| WorkManager | ежедневные уведомления |

---

# Final App Features

## Core Features
- Добавление доходов и расходов
- Категории расходов
- История транзакций
- Баланс
- Статистика
- Настройки
- Offline-first storage
- Автообновление валют
- Напоминания записывать траты

---

# Development Strategy (MOST IMPORTANT)

## The App Must Be Built Incrementally

Ты НЕ делаешь все сразу.

Каждый этап добавляет ОДНУ новую концепцию.

Это ключевая часть обучения.

---

# PHASE 1 — Basic Compose UI + State

## Learning Goals
- Compose basics
- remember {}
- mutableStateOf
- recomposition
- Activity lifecycle basics

## Features
- Один экран
- Поле ввода суммы
- Кнопка "Add Expense"
- Список расходов
- Общий баланс

## Tech
- Compose only
- No ViewModel yet
- State хранится внутри composable

## Concepts Practiced

### Recomposition
Когда добавляется расход → UI автоматически обновляется.

### remember
State не сбрасывается при recomposition.

## Example Use Case
Пользователь вводит:
- Food — 500
- Transport — 200

UI сразу обновляет:
- список
- total balance

---

# PHASE 2 — ViewModel + Lifecycle

## Learning Goals
- ViewModel
- lifecycle awareness
- configuration changes

## Problem Before
При повороте экрана все данные исчезают.

## Solution
Перенос state из composable в ViewModel.

## Features Added
- ViewModel
- uiState class

## Concepts Practiced

### viewModel survives rotation
Данные сохраняются после rotation.

### State Hoisting
UI становится stateless.

---

# PHASE 3 — Navigation

## Learning Goals
- NavHost
- NavController
- routes
- screen arguments

## Screens Added

### Home Screen
- список транзакций

### Add Transaction Screen
- форма добавления

### Statistics Screen
- simple charts

## Concepts Practiced
- navigation graph
- passing arguments
- back stack

---

# PHASE 4 — Coroutines

## Learning Goals
- suspend functions
- Dispatchers
- viewModelScope
- structured concurrency

## Problem Before
Все операции синхронные.

## Features Added
- fake async loading
- delay()
- background operations

## Concepts Practiced

### viewModelScope.launch
Асинхронная загрузка транзакций.

### Dispatchers.IO
Работа с database/network вне main thread.

---

# PHASE 5 — Flow

## Learning Goals
- Flow
- collect
- cold streams
- reactive UI

## Problem Before
UI обновляется вручную.

## Solution
Используем Flow.

## Features Added
- transactionFlow
- live balance updates

## Concepts Practiced

### collectAsState()
Compose слушает Flow.

### Reactive Architecture
Добавил транзакцию → UI обновился автоматически.

---

# PHASE 6 — Room Database

## Learning Goals
- Entity
- DAO
- Database
- Room + KSP

## Problem Before
Данные исчезают после закрытия приложения.

## Features Added
- локальная база данных

## Database Schema

### TransactionEntity
- id
- title
- amount
- category
- date

## Concepts Practiced

### DAO
CRUD операции.

### KSP
Room генерирует код автоматически.

---

# PHASE 7 — Repository Pattern

## Learning Goals
- Repository layer
- separation of concerns

## Architecture Before
ViewModel напрямую работает с Room.

## Architecture After

UI → ViewModel → Repository → Data Source

## Benefits
- cleaner architecture
- easier testing
- easier API integration later

---

# PHASE 8 — Retrofit Networking

## Learning Goals
- Retrofit
- API services
- converters
- suspend API calls

## Features Added
- exchange rate API
- currency conversion

## Example
USD expenses автоматически конвертируются в KGS.

## Concepts Practiced

### Retrofit Service Interface
```kotlin
@GET("latest")
suspend fun getRates(): RatesResponse
```

### Gson/Moshi Converter
JSON → Kotlin objects

---

# PHASE 9 — DataStore

## Learning Goals
- key-value storage
- preferences

## Features Added
Settings:
- dark mode
- selected currency
- onboarding completed

## Why DataStore?
Room — сложные structured data  
DataStore — простые settings

---

# PHASE 10 — Dependency Injection (Manual)

## Learning Goals
- manual dependency container
- inversion of control

## Features Added
AppContainer:
```kotlin
class AppContainer {
    val repository = TransactionRepository(...)
}
```

## Goal
Понять ЗАЧЕМ нужен DI.

---

# PHASE 11 — Hilt Dependency Injection

## Learning Goals
- @Inject
- @Module
- @Provides
- @HiltAndroidApp

## Problem Before
Manual DI становится сложным.

## Solution
Hilt автоматизирует dependencies.

## Concepts Practiced

### Constructor Injection
```kotlin
@Inject constructor(
    private val repository: TransactionRepository
)
```

---

# PHASE 12 — WorkManager

## Learning Goals
- background tasks
- constraints
- periodic work

## Features Added

### Daily Reminder
"Don't forget to track today's expenses"

### Sync Worker
Обновление exchange rates ночью.

## Concepts Practiced

### Constraints
Только при:
- internet available
- battery not low

---

# Recommended Architecture (Final)

```text
UI (Compose)
    ↓
ViewModel
    ↓
Repository
    ↓
Room / Retrofit / DataStore
```

---

# Suggested Package Structure

```text
com.financeflow

├── data
│   ├── local
│   ├── remote
│   ├── repository
│
├── di
│
├── ui
│   ├── screens
│   ├── components
│   ├── navigation
│
├── viewmodel
│
├── worker
│
└── util
```

---

# Gradle Concepts Explained

## Plugins
Расширяют возможности Gradle.

Examples:
```kotlin
plugins {
    id("com.android.application")
    kotlin("android")
    id("com.google.dagger.hilt.android")
}
```

---

## implementation
Подключение библиотек.

Example:
```kotlin
implementation("androidx.compose.ui:ui")
```

---

## ksp
Code generation.

Used by:
- Room
- Hilt

Example:
```kotlin
ksp("androidx.room:room-compiler")
```

---

# Recommended Learning Timeline

| Week | Topic |
|---|---|
| 1 | Compose + State |
| 2 | ViewModel + Lifecycle |
| 3 | Navigation |
| 4 | Coroutines |
| 5 | Flow |
| 6 | Room |
| 7 | Repository Pattern |
| 8 | Retrofit |
| 9 | DataStore |
| 10 | Manual DI |
| 11 | Hilt |
| 12 | WorkManager |

---

# Success Criteria

К концу проекта ты должен уметь:

- объяснить зачем нужен ViewModel
- понимать recomposition
- работать с Flow
- использовать Room
- делать API calls
- строить MVVM architecture
- понимать DI
- использовать background workers
- читать реальные Android production проекты

---

# Optional Advanced Features (After Main Learning)

Если закончишь основную часть:

- Charts
- Multi-currency support
- Firebase Auth
- Cloud sync
- Export to PDF
- Biometric lock
- Widgets
- Offline sync queue

---

# Final Recommendation

Самое важное:
- НЕ прыгать сразу в Hilt/Room/Retrofit.
- Сначала почувствовать проблемы без них.
- Потом добавить технологию и увидеть:
  “А, вот зачем это нужно.”

Именно так обычно лучше всего изучается Android architecture.
