package com.mohit.weatherapp.ui.login

import android.app.Application
import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.mohit.weatherapp.R
import com.mohit.weatherapp.domain.local.AppController
import com.mohit.weatherapp.ui.base.BaseViewModel
import com.sardartravels.utils.extension.LoginValidator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel responsible for handling user authentication (login) flow.
 *
 * Responsibilities:
 * - Manages user input for email and password using LiveData.
 * - Validates inputs via [LoginValidator].
 * - Executes login API through [LoginUseCase].
 * - Persists user session using [AppController].
 * - Exposes error messages, loading state, and success status to the UI layer.
 */
@HiltViewModel
class LoginViewModel @Inject constructor(
    private val application: Application,
    private val loginUseCase: LoginUseCase,
    private val appController: AppController
) : BaseViewModel() {

    /** Application context for resource access. */
    private val context: Context get() = application.applicationContext

    /** LiveData for user email input. */
    val emailLiveData = MutableLiveData<String>()

    /** LiveData for user password input. */
    val passwordLiveData = MutableLiveData<String>()

    /** Email validation error message. */
    private val _emailError = MutableLiveData<String?>()
    val emailError: LiveData<String?> = _emailError

    /** Password validation error message. */
    private val _passwordError = MutableLiveData<String?>()
    val passwordError: LiveData<String?> = _passwordError

    /** General login failure message. */
    private val _errorMessage = MutableLiveData<String>()
    val errorMessage: LiveData<String> = _errorMessage

    /** Indicates login success. */
    val loginSuccess = MutableLiveData<Boolean>()

    /** Indicates loading state during API execution. */
    val isLoading = MutableLiveData<Boolean>()

    /**
     * Called when user updates email field.
     *
     * @param email Current email input.
     */
    fun onEmailChanged(email: String) {
        emailLiveData.value = email
        _emailError.value = null
    }

    /**
     * Called when user updates password field.
     *
     * @param password Current password input.
     */
    fun onPasswordChanged(password: String) {
        passwordLiveData.value = password
        _passwordError.value = null
    }

    /**
     * Validates input and attempts user login.
     *
     * - Validates email and password fields using [LoginValidator].
     * - If valid, executes [LoginUseCase] inside a coroutine scope.
     * - On success: saves email in [AppController] and updates [loginSuccess].
     * - On failure: posts appropriate error message.
     */
    fun login() {
        val email = emailLiveData.value.orEmpty()
        val password = passwordLiveData.value.orEmpty()

        // Step 1: Validate input fields
        val validation = LoginValidator.validate(context, email, password)
        _emailError.value = validation.emailError
        _passwordError.value = validation.passwordError

        if (!validation.isValid) return

        // Step 2: Trigger login API
        viewModelScope.launch {
            isLoading.value = true
            val result = loginUseCase(email, password)
            isLoading.value = false

            result.onSuccess {
                appController.saveEmail(email)
                loginSuccess.postValue(true)
            }.onFailure { throwable ->
                _errorMessage.postValue(
                    throwable.message ?: context.getString(R.string.login_failed)
                )
            }
        }
    }
}
