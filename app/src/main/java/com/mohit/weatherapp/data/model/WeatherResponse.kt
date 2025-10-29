package com.mohit.weatherapp.data.model

/** Represents the complete weather API response. */
data class WeatherResponse(
    val weather: List<Weather>, // List of weather conditions
    val main: Main,             // Main temperature and humidity details
    val sys: Sys,               // System information like country, sunrise, and sunset
    val name: String,         // City or location name
    val timestamp: Long = System.currentTimeMillis()
)

/** Represents a single weather condition (e.g., Clear, Rain). */
data class Weather(
    val main: String,           // Main weather condition
    val description: String,    // Detailed weather description
    val icon: String            // Icon identifier for weather condition
)

/** Represents main temperature and humidity details. */
data class Main(
    val temp: Double,           // Current temperature
    val feels_like: Double,     // Feels-like temperature
    val humidity: Int           // Current humidity percentage
)

/** Represents system-level weather info like country and sunrise/sunset times. */
data class Sys(
    val country: String,        // Country code (e.g., "IN", "US")
    val sunrise: Long,          // Sunrise time in Unix format
    val sunset: Long            // Sunset time in Unix format
)
