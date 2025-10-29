package com.mohit.weatherapp.data.network

/**
 * A sealed class representing the possible outcomes of an API request.
 *
 * It encapsulates loading, success, and error states to handle network operations elegantly.
 *
 * @param T The type of successful response data.
 */
sealed class ApiResult<out T> {

    /**
     * Represents the loading state of an API request,
     * indicating that the operation is currently in progress.
     */
    object Loading : ApiResult<Nothing>()

    /**
     * Represents a successful API response containing data of type [T].
     *
     * @property data The successful response data.
     */
    data class Success<T>(val data: T) : ApiResult<T>()

    /**
     * Represents an error state for an API request.
     *
     * @property message An error message describing the failure.
     */
    data class Error(val message: String) : ApiResult<Nothing>()
}
