package com.mohit.weatherapp.data.repository
import com.mohit.weatherapp.data.model.WeatherResponse
import com.mohit.weatherapp.domain.remote.WeatherApiService
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Repository responsible for fetching weather data from the remote API.
 *
 * @property apiService Retrofit service used to perform network requests.
 */
@Singleton
class WeatherRepository @Inject constructor(
    private val apiService: WeatherApiService
) {

    /**
     * Fetches the current weather information based on geographic coordinates.
     *
     * @param lat Latitude of the location.
     * @param lon Longitude of the location.
     * @return [WeatherResponse] containing current weather details.
     */
    suspend fun getCurrentWeather(lat: Double, lon: Double): WeatherResponse {
        return apiService.getCurrentWeather(lat, lon)
    }
}
