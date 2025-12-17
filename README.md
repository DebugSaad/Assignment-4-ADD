# Offline-First User Directory App (Android)

## Project Overview
This Android application demonstrates a complete offline-first architecture using **Kotlin**. It fetches user data from a public REST API, stores it locally in an **SQLite Database** for offline access, and presents it in a Material Design interface. The app includes advanced features like dynamic theme switching, persistent authentication state, and in-app web browsing.

## Key Features
* **Authentication Flow:** Simulated login screen with persistent state management (using `SharedPreferences`). User remains logged in across app restarts.
* **Theme Management:** Runtime toggle between **Light** and **Dark** modes, saved in user preferences.
* **API Integration:** Fetches real-time data from `JSONPlaceholder API` using **Retrofit**.
* **Offline Support:** Automatically falls back to **SQLite Database** when there is no internet connection.
* **WebView Integration:** Integrated in-app browser to view user websites without leaving the application.
* **Advanced UI:** Implements `RecyclerView`, Custom Adapters, Popup Menus, and Material Cards.

## Technical Stack
* **Language:** Kotlin
* **Networking:** Retrofit 2, GSON Converter
* **Database:** Native SQLite (SQLiteOpenHelper)
* **Storage:** SharedPreferences (For flags and settings)
* **UI Components:** XML, ConstraintLayout, CardView, WebView
* **Architecture:** Separation of concerns (Activities, Adapters, Database Helper, API Service)

## Application Flow
1.  **Launch:** Checks `isLoggedIn` flag. Redirects to **Login Activity** or **Main Activity**.
2.  **Main Screen:**
    * Attempts to fetch data from API.
    * **Success:** Saves data to SQLite and updates UI.
    * **Failure:** Loads data from SQLite (Offline Mode).
3.  **Interactions:**
    * **Tap Item:** Opens the user's website in a `WebView`.
    * **Long Press:** Shows a Context/Popup Menu (Edit/Delete options).
    * **Menu Option:** Toggle Theme or Logout.

## Prerequisites
* Android Studio (Ladybug/Koala or newer)
* Minimum SDK: API 24 (Android 7.0)
* Target SDK: API 34/35

## Setup & Installation
1.  **Clone/Download** the repository.
2.  Open the project in **Android Studio**.
3.  Wait for the **Gradle Sync** to complete.
4.  Ensure the device/emulator has an active internet connection for the first run.
5.  Click **Run**.

## Project Structure
```text
com.example.assignment4
│
├── ApiService.kt       # Retrofit Interface
├── DatabaseHelper.kt   # SQLite Database Operations
├── User.kt             # Data Model
├── UserAdapter.kt      # RecyclerView Adapter
├── PrefManager.kt      # SharedPreferences Helper
│
├── MainActivity.kt     # List Display & Logic
├── LoginActivity.kt    # Auth Screen
└── WebViewActivity.kt  # In-App Browser
