package com.mohit.weatherapp.ui.main

import androidx.lifecycle.ViewModel
import com.mohit.weatherapp.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/** ViewModel for [MainActivity], responsible for handling user session and logout actions. */
@HiltViewModel
class MainActivityViewModel @Inject constructor(
    private val authRepository: AuthRepository  // Repository managing authentication operations
) : ViewModel() {

    /** Logs out the current user by delegating to [AuthRepository.logoutUser]. */
    suspend fun logoutUser(): Result<Unit> {
        return authRepository.logoutUser()
    }
}
