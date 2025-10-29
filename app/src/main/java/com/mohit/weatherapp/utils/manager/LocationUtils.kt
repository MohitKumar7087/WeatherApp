package com.mohit.weatherapp.utils.manager

import android.content.Context
import android.location.Address
import android.location.Geocoder
import android.os.Build
import com.mohit.weatherapp.R
import kotlinx.coroutines.suspendCancellableCoroutine
import java.util.*
import kotlin.coroutines.resume
/**
 * Utility object for handling location-related operations.
 */
object LocationUtils {

    /**
     * Returns a readable address from latitude and longitude coordinates.
     * @param context the application context used for Geocoder.
     * @param latitude the latitude value.
     * @param longitude the longitude value.
     * @return a human-readable address string.
     */
    suspend fun getAddressFromLatLon(
        context: Context,
        latitude: Double,
        longitude: Double
    ): String = suspendCancellableCoroutine { continuation ->
        try {
            val geocoder = Geocoder(context, Locale.getDefault())

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                // ✅ Modern async method (non-deprecated)
                geocoder.getFromLocation(latitude, longitude, 1, object : Geocoder.GeocodeListener {
                    override fun onGeocode(addresses: MutableList<Address>) {
                        val result = parseAddress(addresses)
                        continuation.resume(result)
                    }

                    override fun onError(errorMessage: String?) {
                        continuation.resume(context.getString(R.string.location_not_available))
                    }
                })
            } else {
                // ✅ Backward-compatible for older devices
                val addresses = geocoder.getFromLocation(latitude, longitude, 1)
                val result = parseAddress(addresses)
                continuation.resume(result)
            }

        } catch (e: Exception) {
            e.printStackTrace()
            continuation.resume(context.getString(R.string.location_not_available))
        }
    }

    /**
     * Extracts city, state, country, and postal code from an address list.
     * @param addresses list of Address objects returned by Geocoder.
     * @return formatted location string or "Unknown Location" if unavailable.
     */
    private fun parseAddress(addresses: List<Address>?): String {
        if (addresses.isNullOrEmpty()) return "Unknown Location"
        val address = addresses[0]

        val city = address.locality ?: address.subAdminArea ?: "Unknown City"
        val state = address.adminArea ?: ""
        val country = address.countryName ?: "Unknown Country"
        val postalCode = address.postalCode ?: ""

        val parts = listOf(city, state, country, postalCode).filter { it.isNotBlank() }
        return parts.joinToString(", ")
    }
}
