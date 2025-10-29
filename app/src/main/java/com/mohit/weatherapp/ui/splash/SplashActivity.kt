package com.mohit.weatherapp.ui.splash

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.mohit.weatherapp.databinding.ActivitySplashBinding
import com.mohit.weatherapp.domain.local.AppController
import com.mohit.weatherapp.ui.login.LoginActivity
import com.mohit.weatherapp.ui.main.MainActivity
import com.mohit.weatherapp.utils.extension.launchActivity
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Splash screen activity responsible for showing the initial loading screen and navigating to the next screen.
 */
@SuppressLint("CustomSplashScreen")
@AndroidEntryPoint
class SplashActivity : AppCompatActivity() {

    // View binding for the splash layout
    private lateinit var binding: ActivitySplashBinding

    // AppController instance injected via Hilt for user data access
    @Inject
    lateinit var appController: AppController

    /**
     * Called when the activity is created; sets up the splash screen and triggers navigation.
     * @param savedInstanceState previously saved state bundle.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Add a short delay before navigating to the next screen
        CoroutineScope(Dispatchers.Main).launch {
            delay(1000)
            navigateNext()
        }
    }

    /**
     * Navigates to MainActivity if the user is logged in; otherwise opens LoginActivity.
     */
    private fun navigateNext() {
        val savedUser = appController.getEmail()
        if (!savedUser.isNullOrEmpty()) {
            launchActivity(MainActivity::class.java, finishCurrent = true)
        } else {
            launchActivity(LoginActivity::class.java, finishCurrent = true)
        }
    }
}
