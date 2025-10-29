package com.mohit.weatherapp.domain.remote

import com.mohit.weatherapp.BuildConfig
import com.mohit.weatherapp.data.model.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

/** Retrofit service for fetching current weather data from API. */
interface WeatherApiService {

    /** Get current weather by latitude and longitude. */
    @GET("weather")
    suspend fun getCurrentWeather(
        @Query("lat") lat: Double,
        @Query("lon") lon: Double,
        @Query("appid") apiKey: String = BuildConfig.WEATHER_KEY,
        @Query("units") units: String = "metric"
    ): WeatherResponse
}
