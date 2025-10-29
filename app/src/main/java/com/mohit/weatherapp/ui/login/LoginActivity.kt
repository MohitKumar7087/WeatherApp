package com.mohit.weatherapp.ui.login

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.mohit.weatherapp.databinding.ActivityLoginBinding
import com.mohit.weatherapp.domain.local.AppController
import com.mohit.weatherapp.ui.main.MainActivity
import com.mohit.weatherapp.ui.signup.SignupActivity
import com.mohit.weatherapp.utils.extension.launchActivity
import com.mohit.weatherapp.utils.manager.ConnectionManager
import com.mohit.weatherapp.utils.manager.ProgressUtils
import com.sardartravels.utils.extension.setOnTextChanged
import com.sardartravels.utils.extension.showErrorSnackbar
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

/** Activity that handles user login functionality and navigation to the main screen. */
@AndroidEntryPoint
class LoginActivity : AppCompatActivity() {

    /** Manages network connectivity status. */
    @Inject
    lateinit var connectionManager: ConnectionManager

    /** Displays and hides progress indicators during API calls. */
    @Inject
    lateinit var progressUtils: ProgressUtils

    /** Handles global app preferences and session management. */
    @Inject
    lateinit var appController: AppController

    /** ViewModel that manages login business logic and state. */
    private val loginViewModel: LoginViewModel by viewModels()

    /** ViewBinding instance for accessing layout views safely. */
    private val binding by lazy { ActivityLoginBinding.inflate(layoutInflater) }

    /** Initializes UI, observers, and listeners when the activity is created. */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        initObservers()
        setupTextWatchers()
        clickClickListener()
    }

    /** Handles click actions for Login and SignUp buttons. */
    private fun clickClickListener() {
        // On login button click, validate inputs and perform login
        binding.btnLogin.setOnClickListener {
            loginViewModel.onEmailChanged(binding.editEmail.text.toString().trim())
            loginViewModel.onPasswordChanged(binding.editPassword.text.toString().trim())
            if (connectionManager.isNetworkConnectionAvailable(this)) {
                loginViewModel.login()
            }
        }

        // Navigate to SignupActivity on SignUp text click
        binding.tvSignUp.setOnClickListener {
            launchActivity(SignupActivity::class.java, finishCurrent = true)
        }
    }

    /** Sets text change listeners on email and password fields to update ViewModel in real-time. */
    private fun setupTextWatchers() {
        binding.editEmail.setOnTextChanged {
            loginViewModel.onEmailChanged(it)
        }
        binding.editPassword.setOnTextChanged {
            loginViewModel.onPasswordChanged(it)
        }
    }

    /** Observes LiveData from ViewModel to handle UI state updates like errors, loading, and navigation. */
    private fun initObservers() {
        // Show error messages as snackbars
        loginViewModel.errorMessage.observe(this) { message ->
            message?.let {
                findViewById<View>(android.R.id.content).showErrorSnackbar(it)
            }
        }

        // Display email validation errors
        loginViewModel.emailError.observe(this) { error ->
            binding.emailInputLayout.error = error
        }

        // Display password validation errors
        loginViewModel.passwordError.observe(this) { error ->
            binding.passwordInputLayout.error = error
        }

        // Show/hide progress loader during API calls
        loginViewModel.isLoading.observe(this) { loading ->
            if (loading) progressUtils.showProgress(this)
            else progressUtils.hideProgress()
        }

        // Navigate to MainActivity on successful login
        loginViewModel.loginSuccess.observe(this) { success ->
            if (success) {
                launchActivity(MainActivity::class.java, finishCurrent = true)
            }
        }
    }
}
