# WeatherApp

A **modern Android weather application** built with **Kotlin**, **Jetpack Components**, **Hilt Dependency Injection**, and **MVVM architecture**.  
The app integrates with the **OpenWeather API** to display **real-time weather data** and maintains a **history** of previously fetched weather results.  
It also supports **Firebase Authentication**, **location-based weather**, and **offline storage** — all wrapped in a clean, intuitive UI.

---

## Features

-  **User Authentication**
    - Register and log in using **Firebase Authentication**

-  **Current Weather Tab**
    - Shows weather details for your current location
    - Displays:
        - City & Country
        - Temperature (°C)
        - Sunrise / Sunset times
        - Weather condition icon

-  **Weather History Tab**
    - Displays a timeline of all previously fetched weather data
    - Works **offline** using local storage

-  **Location Detection**
    - Automatically detects device location for fetching current weather

-  **Dynamic Icons**
    -  Sun icon by day
    -  Moon icon after 6 PM
    -  Rain icon when raining

-  **MVVM + Hilt**
    - Clean architecture with proper separation of concerns
    - Testable and scalable codebase

---

##  App Structure

WeatherApp/
├── di/ # Dependency Injection modules (Network, Auth, Location)
├── data/ # Models, Repositories, and Network Layer
├── domain/ # UseCases, API interfaces, Storage controller
├── ui/ # Activities, Fragments for Login, Weather, and History
└── utils/ # Common utilities and managers

---

##  Tech Stack

- **Language:** Kotlin
- **Architecture:** MVVM (Model-View-ViewModel)
- **Dependency Injection:** Hilt
- **Network:** Retrofit + Coroutines
- **Database:** SharedPref (for offline weather history)
- **Authentication:** Firebase Auth
- **Location:** FusedLocationProviderClient
- **UI:** XML-based with Fragments & ViewModels
- **Coroutines / Flow:** For async data streams

---

##  Setup Instructions
Add Your OpenWeather API Key
Register for a free API key at OpenWeatherMap
Add your API key in local.properties or as a BuildConfig field:
WEATHERKEY=your_api_key