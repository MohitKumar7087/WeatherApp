package com.mohit.weatherapp.ui.signup

import android.app.Application
import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.mohit.weatherapp.R
import com.mohit.weatherapp.ui.base.BaseViewModel
import com.sardartravels.utils.extension.SignupValidator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Handles user signup logic, validation, and state management for the signup screen.
 */
@HiltViewModel
class SignupViewModel @Inject constructor(
    private val application: Application,
    private val registerUseCase: RegisterUseCase
) : BaseViewModel() {

    private val context: Context get() = application.applicationContext

    // LiveData for input fields
    val emailLiveData = MutableLiveData<String>()
    val passwordLiveData = MutableLiveData<String>()
    val confirmPasswordLiveData = MutableLiveData<String>()

    // LiveData for validation errors
    private val _emailError = MutableLiveData<String?>()
    val emailError: LiveData<String?> = _emailError

    private val _passwordError = MutableLiveData<String?>()
    val passwordError: LiveData<String?> = _passwordError

    private val _confirmPasswordError = MutableLiveData<String?>()
    val confirmPasswordError: LiveData<String?> = _confirmPasswordError

    // LiveData for UI state
    private val _errorMessage = MutableLiveData<String>()
    val errorMessage: LiveData<String> = _errorMessage
    val signupSuccess = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    /** Updates email value and clears email error. */
    fun onEmailChanged(email: String) {
        emailLiveData.value = email
        _emailError.value = null
    }

    /** Updates password value and clears password error. */
    fun onPasswordChanged(password: String) {
        passwordLiveData.value = password
        _passwordError.value = null
    }

    /** Updates confirm password value and clears confirm password error. */
    fun onConfirmPasswordChanged(confirmPassword: String) {
        confirmPasswordLiveData.value = confirmPassword
        _confirmPasswordError.value = null
    }

    /** Validates input fields, triggers signup use case, and updates UI state. */
    fun signup() {
        val email = emailLiveData.value.orEmpty()
        val password = passwordLiveData.value.orEmpty()
        val confirmPassword = confirmPasswordLiveData.value.orEmpty()

        // Run validation
        val validation = SignupValidator.validate(context, email, password, confirmPassword)

        _emailError.value = validation.emailError
        _passwordError.value = validation.passwordError
        _confirmPasswordError.value = validation.confirmPasswordError

        if (!validation.isValid) return

        // Launch signup coroutine
        viewModelScope.launch {
            isLoading.value = true
            val result = registerUseCase(email, confirmPassword)
            isLoading.value = false

            result.onSuccess {
                signupSuccess.postValue(true)
            }.onFailure {
                _errorMessage.postValue(it.message ?: context.getString(R.string.signup_failed))
            }
        }
    }
}
