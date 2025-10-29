package com.mohit.weatherapp.utils.location

import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import android.location.Location
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton
import android.content.Context
/**
 * Manages location permissions and retrieves the user's current location.
 */
@Singleton
class LocationManagerHelper @Inject constructor(
    @ApplicationContext private val context: Context
) {
    // Client used to access the fused location provider service
    private lateinit var fusedClient: FusedLocationProviderClient
    // Callback invoked with latitude and longitude when location is fetched
    private var callback: ((Double, Double) -> Unit)? = null

    companion object {
        // Request code for location permission result callback
        private const val LOCATION_PERMISSION_REQUEST_CODE = 1001
    }
    /**
     * Initializes the location client and checks location permissions.
     * @param activity the current activity requesting location access.
     * @param onLocationUpdate callback invoked with latitude and longitude.
     */
    fun init(activity: Activity, onLocationUpdate: (Double, Double) -> Unit) {
        fusedClient = LocationServices.getFusedLocationProviderClient(activity)
        callback = onLocationUpdate
        checkAndRequestLocationPermissions(activity)
    }
    /**
     * Checks for location permissions and requests them if not granted.
     * @param activity the current activity requesting permissions.
     */
    fun checkAndRequestLocationPermissions(activity: Activity) {
        val fine = Manifest.permission.ACCESS_FINE_LOCATION
        val coarse = Manifest.permission.ACCESS_COARSE_LOCATION

        if (ContextCompat.checkSelfPermission(activity, fine) != PackageManager.PERMISSION_GRANTED ||
            ContextCompat.checkSelfPermission(activity, coarse) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                activity,
                arrayOf(fine, coarse),
                LOCATION_PERMISSION_REQUEST_CODE
            )
        } else {
            getCurrentLocation()
        }
    }
    /**
     * Handles the result of a permission request.
     * @param requestCode the request code from the permission dialog.
     * @param grantResults the results of the permission request.
     */
    fun handlePermissionsResult(requestCode: Int, grantResults: IntArray) {
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE &&
            grantResults.isNotEmpty() &&
            grantResults.all { it == PackageManager.PERMISSION_GRANTED }
        ) {
            getCurrentLocation()
        }
    }
    /**
     * Retrieves the last known device location and invokes the callback.
     */
    private fun getCurrentLocation() {
        if (!::fusedClient.isInitialized) return
        val fine = Manifest.permission.ACCESS_FINE_LOCATION
        if (ContextCompat.checkSelfPermission(context, fine) == PackageManager.PERMISSION_GRANTED) {
            fusedClient.lastLocation.addOnSuccessListener { location: Location? ->
                location?.let {
                    callback?.invoke(it.latitude, it.longitude)
                }
            }
        }
    }
}
