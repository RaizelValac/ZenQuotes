# ZenQuotes 🧘‍♂️

A modern Android application that fetches daily inspirational quotes and allows users to save their favorites for offline viewing. Built to demonstrate **Offline-First Architecture**.

## 📱 Features
* **Get Quotes:** Fetches random quotes from the ZenQuotes API.
* **Save Favorites:** Persists quotes locally using Room Database.
* **Offline Mode:** Saved quotes are viewable without an internet connection.
* **MVVM Architecture:** Clean separation of concerns using Repository pattern.

## 🛠 Tech Stack
* **Language:** Kotlin
* **UI:** Jetpack Compose (Material 3)
* **Dependency Injection:** Dagger Hilt
* **Network:** Retrofit + Gson
* **Database:** Room (SQLite)
* **Concurrency:** Coroutines & Flow

## 🏗 Architecture
**Data Layer:**
* `QuoteApi`: Fetches data from the web.
* `QuoteDao`: Handles local storage.
* `QuoteRepository`: decisions on where to get data.

**UI Layer:**
* `QuotesViewModel`: Manages UI state and business logic.
* `QuoteScreen`: Displays the data using Composable functions.

