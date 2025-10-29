package com.mohit.weatherapp.ui.main.featureweather.currentweather

import android.app.Activity
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mohit.weatherapp.data.model.WeatherResponse
import com.mohit.weatherapp.data.repository.WeatherRepository
import com.mohit.weatherapp.domain.local.AppController
import com.mohit.weatherapp.domain.usecase.GetCurrentWeatherUseCase
import com.mohit.weatherapp.utils.location.LocationManagerHelper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

/** ViewModel for fetching and managing current weather data based on user location. */
@HiltViewModel
class CurrentWeatherViewModel @Inject constructor(
    private val locationManagerHelper: LocationManagerHelper,  // Manages location updates
    repository: WeatherRepository,  // Provides weather data from remote API
    private val appController: AppController  // Added for saving locally
) : ViewModel() {

    private val getWeatherUseCase = GetCurrentWeatherUseCase(repository)  // UseCase to fetch weather info

    private val _location = MutableLiveData<Pair<Double, Double>>()  // Stores current latitude & longitude
    val location: LiveData<Pair<Double, Double>> = _location

    private val _weatherData = MutableLiveData<WeatherResponse>()  // Holds weather API response
    val weatherData: LiveData<WeatherResponse> = _weatherData

    private val _loading = MutableLiveData<Boolean>()  // Indicates data loading state
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String>()  // Holds any error messages
    val error: LiveData<String> = _error

    private var hasFetchedWeatherOnce = false

    /** Initializes location updates and triggers weather fetch on receiving coordinates. */
    fun initLocation(activity: Activity) {
        locationManagerHelper.init(activity) { lat, lon ->
            if (!hasFetchedWeatherOnce) {
                hasFetchedWeatherOnce = true
                _location.postValue(lat to lon)
            }
        }
    }

    /** Fetches weather data for given coordinates via [GetCurrentWeatherUseCase]. */
    fun fetchWeather(lat: Double, lon: Double) {
        viewModelScope.launch {
            _loading.value = true
            val result = getWeatherUseCase(lat, lon)
            _loading.value = false

            result.onSuccess { response ->
                // Add unique timestamp before saving
                val weatherWithTime = response.copy(timestamp = System.currentTimeMillis())

                // Save to local history
                appController.saveWeatherHistoryItem(weatherWithTime)

                // Update LiveData
                _weatherData.postValue(weatherWithTime)
            }.onFailure {
                _error.postValue(it.localizedMessage ?: "Something went wrong.")
            }
        }
    }
}
