package com.mohit.weatherapp.ui.main.featureweather.weatherhistory

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.mohit.weatherapp.data.model.WeatherResponse
import com.mohit.weatherapp.domain.local.AppController
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/**
 * ViewModel responsible for providing weather history data to the UI.
 * Uses [AppController] to fetch locally stored weather records.
 *
 * @property appController Provides access to local weather data storage.
 */
@HiltViewModel
class WeatherHistoryViewModel @Inject constructor(
    private val appController: AppController // Injected dependency for accessing stored data
) : ViewModel() {

    // Backing property for weather history list
    private val _weatherHistory = MutableLiveData<List<WeatherResponse>>()

    // Public LiveData exposed to the UI
    val weatherHistory: LiveData<List<WeatherResponse>> = _weatherHistory

    /**
     * Loads saved weather history from local storage
     * and updates [_weatherHistory] LiveData.
     */
    fun loadWeatherHistory() {
        _weatherHistory.value = appController.getWeatherHistory()
    }
}
