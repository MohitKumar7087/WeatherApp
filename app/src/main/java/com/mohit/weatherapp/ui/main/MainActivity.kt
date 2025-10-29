package com.mohit.weatherapp.ui.main

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.viewModels
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.mohit.weatherapp.R
import com.mohit.weatherapp.databinding.ActivityMainBinding
import com.mohit.weatherapp.domain.local.AppController
import com.mohit.weatherapp.ui.login.LoginActivity
import com.mohit.weatherapp.utils.extension.launchActivity
import com.mohit.weatherapp.utils.manager.ConnectionManager
import com.mohit.weatherapp.utils.manager.DialogManager
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

/** Main activity hosting weather fragments and managing logout flow. */
@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private val binding by lazy { ActivityMainBinding.inflate(layoutInflater) }  // View binding for activity layout

    @Inject
    lateinit var appController: AppController  // Manages app preferences and session data

    @Inject
    lateinit var dialogManager: DialogManager  // Handles confirmation dialogs

    @Inject
    lateinit var connectionManager: ConnectionManager  // Checks network connectivity

    private val mainActivityViewModel: MainActivityViewModel by viewModels()  // ViewModel for logout operations

    /** Initializes navigation, toolbar, and UI setup. */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)

        val navView: BottomNavigationView = binding.navView

        // Setup navigation controller
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment_activity_main) as NavHostFragment
        val navController = navHostFragment.navController

        val appBarConfiguration = AppBarConfiguration(
            setOf(R.id.navigation_current_weather, R.id.navigation_weather_history)
        )
        setupActionBarWithNavController(navController, appBarConfiguration)
        navView.setupWithNavController(navController)
    }

    /** Inflates the top app bar menu. */
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.top_appbar_menu, menu)
        return true
    }

    /** Handles toolbar menu item clicks such as logout. */
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_logout -> {
                logout()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    /** Shows logout confirmation dialog and clears session on confirmation. */
    private fun logout() {
        dialogManager.showDialog(
            context = this,
            title = getString(R.string.app_name),
            message = getString(R.string.logout_confirmation_title),
            negativeButtonText = getString(R.string.no),
            positiveButtonText = getString(R.string.yes),
            positiveButtonAction = {
                if (connectionManager.isNetworkConnectionAvailable(this)) {
                    lifecycleScope.launch {
                        val result = mainActivityViewModel.logoutUser()
                        result.onSuccess {
                            appController.clearPref()
                            launchActivity(LoginActivity::class.java, finishCurrent = true)
                        }.onFailure { e ->
                            e.printStackTrace()
                        }
                    }
                }
            }
        )
    }
}
