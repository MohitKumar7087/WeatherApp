package com.mohit.weatherapp.domain.usecase

import com.mohit.weatherapp.data.model.WeatherResponse
import com.mohit.weatherapp.data.repository.WeatherRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Use case class responsible for fetching current weather data.
 *
 * This class acts as a bridge between the ViewModel and [WeatherRepository],
 * encapsulating the logic to retrieve weather data for the given coordinates.
 * It executes network requests safely inside a coroutine on the IO dispatcher.
 *
 * @property repository Repository that provides weather data from remote API.
 */
class GetCurrentWeatherUseCase(
    private val repository: WeatherRepository
) {
    /**
     * Invokes the use case to fetch weather information for a specific location.
     *
     * @param latitude Latitude of the target location.
     * @param longitude Longitude of the target location.
     * @return [Result] wrapping [WeatherResponse] on success, or an error on failure.
     */
    suspend operator fun invoke(
        latitude: Double,
        longitude: Double
    ): Result<WeatherResponse> {
        return withContext(Dispatchers.IO) {
            try {
                val response = repository.getCurrentWeather(latitude, longitude)
                Result.success(response)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}
