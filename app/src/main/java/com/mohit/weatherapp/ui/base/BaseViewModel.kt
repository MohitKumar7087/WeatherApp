package com.mohit.weatherapp.ui.base

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.mohit.weatherapp.data.network.ApiResult

/**
 * A base ViewModel class providing common UI state handling for loading and error messages.
 *
 * Responsibilities:
 * - Maintains a generic loading state through [loadingLiveData].
 * - Maintains a generic error state through [errorLiveData].
 * - Provides helper functions to update these states.
 * - Handles [ApiResult] objects to automatically update loading and error states.
 */
open class BaseViewModel : ViewModel() {

    /** LiveData representing a generic loading state for UI components. */
    val loadingLiveData = MutableLiveData<Boolean>()

    /** LiveData representing a generic error message for UI components. */
    val errorLiveData = MutableLiveData<String>()

    /**
     * Updates the loading state.
     *
     * @param isLoading true if an operation is in progress, false otherwise.
     */
    fun setLoading(isLoading: Boolean) {
        loadingLiveData.postValue(isLoading)
    }

    /**
     * Updates the error message state.
     *
     * @param message The error message to display.
     */
    fun showError(message: String) {
        errorLiveData.postValue(message)
    }

    /**
     * Handles an [ApiResult] object and automatically updates
     * the generic loading and error states.
     *
     * @param result The [ApiResult] to process.
     * @onSuccess Unit.
     */
    fun <T> handleApiResult(
        result: ApiResult<T>,
        onSuccess: ((T) -> Unit)? = null
    ) {
        when (result) {
            is ApiResult.Loading -> setLoading(true)
            is ApiResult.Success -> {
                setLoading(false)
                onSuccess?.invoke(result.data)
            }

            is ApiResult.Error -> {
                setLoading(false)
                showError(result.message)
            }
        }
    }
}