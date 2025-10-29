package com.mohit.weatherapp.domain.local
import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import kotlin.reflect.KClass
import androidx.core.content.edit
import com.google.gson.reflect.TypeToken
import com.mohit.weatherapp.data.model.WeatherResponse
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Wrapper around SharedPreferences for app-level storage.
 * Provided as a singleton via Hilt.
 */
@Singleton
class AppController  @Inject constructor(@ApplicationContext context: Context) {

    private val preferences: SharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    private val gson: Gson = Gson()

    companion object {
        private const val PREF_NAME = "WeatherAppPrefs"
    }

    /**
     * Keys used for storing specific objects in the preferences.
     */
    object Key {
        const val USER_EMAIL = "email"
        const val WEATHER_HISTORY = "weather_history"
    }

    // Primitive types
    fun put(key: String, value: String) = preferences.edit { putString(key, value) }
    fun getString(key: String, default: String = ""): String = preferences.getString(key, default) ?: default

    /**
     * Save logged-in user data.
     */
    fun saveEmail(user: String) {
        put(Key.USER_EMAIL, user)
    }

    /**
     * Retrieve saved logged-in user data.
     */
    fun getEmail(): String? {
        return getString(Key.USER_EMAIL, "")
    }

    /**
     * Save a complete WeatherResponse object to the local history list.
     * Keeps latest first (like timeline).
     */
    fun saveWeatherHistoryItem(weather: WeatherResponse) {
        val history = getWeatherHistory().toMutableList()

        // Only add if this exact timestamp+city combo doesn’t exist already
        val alreadyExists = history.any { it.name == weather.name && it.timestamp == weather.timestamp }
        if (!alreadyExists) {
            history.add(0, weather) // add new at top
            val json = gson.toJson(history)
            preferences.edit { putString(Key.WEATHER_HISTORY, json) }
        }
    }

    /**
     * Get all locally saved WeatherResponse entries.
     */
    fun getWeatherHistory(): List<WeatherResponse> {
        val json = preferences.getString(Key.WEATHER_HISTORY, null) ?: return emptyList()
        val type = object : TypeToken<List<WeatherResponse>>() {}.type
        return gson.fromJson(json, type)
    }

    /**
     * Clear all shared preference data.
     */
    fun clearPref() {
        preferences.edit { clear() }
    }
}