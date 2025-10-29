package com.mohit.weatherapp.utils.manager

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import com.mohit.weatherapp.R
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Manages network connectivity checks and handles scenarios where no internet is available.
 *
 * Provides a method to verify if the device is connected to a network via Wi-Fi,
 * cellular, Ethernet, or Bluetooth. If no network is detected, it displays a
 * no-internet alert dialog using [DialogManager].
 */
@Singleton
class ConnectionManager @Inject constructor() {

    /** Instance of [DialogManager] used to show no-internet dialog. */
    @Inject
    lateinit var dialogManager: DialogManager

    /**
     * Checks whether the device has an active internet connection.
     *
     * The method verifies network availability via multiple transport types
     * (Wi-Fi, cellular, Ethernet, Bluetooth). If no active network is found,
     * a no-internet dialog is displayed.
     *
     * @param context Context used to access system services and display dialogs.
     * @return `true` if the device is connected to a network, `false` otherwise.
     */
    fun isNetworkConnectionAvailable(context: Context): Boolean {
        val connectivityManager =
            context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = connectivityManager.activeNetwork
        val capabilities = connectivityManager.getNetworkCapabilities(network)

        // Determine connectivity based on available transport types
        val isConnected = capabilities != null && (
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
                        capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) ||
                        capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) ||
                        capabilities.hasTransport(NetworkCapabilities.TRANSPORT_BLUETOOTH)
                )

        return if (isConnected) {
            true
        } else {
            // Show dialog when no internet connection is detected
            dialogManager.showDialog(
                context = context,
                title = context.getString(R.string.no_internet_title),
                message = context.getString(R.string.no_internet_message),
                positiveButtonText = context.getString(R.string.ok),
            )
            false
        }
    }
}