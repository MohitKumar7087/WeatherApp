package com.mohit.weatherapp.ui.signup

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.mohit.weatherapp.databinding.ActivitySignupBinding
import com.mohit.weatherapp.ui.login.LoginActivity
import com.mohit.weatherapp.utils.extension.launchActivity
import com.mohit.weatherapp.utils.manager.ConnectionManager
import com.mohit.weatherapp.utils.manager.ProgressUtils
import com.sardartravels.utils.extension.setOnTextChanged
import com.sardartravels.utils.extension.showErrorSnackbar
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

/** Activity for handling user signup flow and navigation to Login screen. */
@AndroidEntryPoint
class SignupActivity : AppCompatActivity() {

    @Inject lateinit var connectionManager: ConnectionManager  // Checks internet availability
    @Inject lateinit var progressUtils: ProgressUtils          // Shows and hides progress dialog

    private val signupViewModel: SignupViewModel by viewModels()  // ViewModel for signup logic
    private val binding by lazy { ActivitySignupBinding.inflate(layoutInflater) }  // View binding

    /** Called when activity is created; initializes UI and observers. */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        initObservers()
        setupTextWatchers()
        clickListener()
    }

    /** Sets up button click listener for signup action. */
    private fun clickListener() {
        binding.btnSignup.setOnClickListener {
            signupViewModel.onEmailChanged(binding.editEmail.text.toString().trim())
            signupViewModel.onPasswordChanged(binding.editPassword.text.toString().trim())
            signupViewModel.onConfirmPasswordChanged(binding.editConfirmPassword.text.toString().trim())

            // Trigger signup only if network is available
            if (connectionManager.isNetworkConnectionAvailable(this)) {
                signupViewModel.signup()
            }
        }
    }

    /** Adds text change listeners to clear errors and update ViewModel fields. */
    private fun setupTextWatchers() {
        binding.editEmail.setOnTextChanged { signupViewModel.onEmailChanged(it) }
        binding.editPassword.setOnTextChanged { signupViewModel.onPasswordChanged(it) }
        binding.editConfirmPassword.setOnTextChanged { signupViewModel.onConfirmPasswordChanged(it) }
    }

    /** Observes LiveData from ViewModel to update UI state accordingly. */
    private fun initObservers() {
        signupViewModel.errorMessage.observe(this) { message ->
            message?.let { findViewById<View>(android.R.id.content).showErrorSnackbar(it) }
        }

        signupViewModel.emailError.observe(this) { error ->
            binding.emailInputLayout.error = error
        }

        signupViewModel.passwordError.observe(this) { error ->
            binding.passwordInputLayout.error = error
        }

        signupViewModel.confirmPasswordError.observe(this) { error ->
            binding.confirmPasswordInputLayout.error = error
        }

        signupViewModel.isLoading.observe(this) {
            if (it) progressUtils.showProgress(this)
            else progressUtils.hideProgress()
        }

        signupViewModel.signupSuccess.observe(this) {
            launchActivity(LoginActivity::class.java, finishCurrent = true)
        }
    }
}
