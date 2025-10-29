package com.mohit.weatherapp.utils.common
import android.content.Context
import com.mohit.weatherapp.R
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
/**
 * Provides common utility functions for formatting weather data and time.
 */
object Common {

    /**
     * Converts a Unix timestamp (in seconds) to a formatted time string (e.g., "06:45 AM").
     * @param unixTime Unix time in seconds.
     * @param locale locale for time formatting, defaults to device locale.
     * @return formatted local time string.
     */
    fun formatUnixTimeToLocal(unixTime: Long, locale: Locale = Locale.getDefault()): String {
        val sdf = SimpleDateFormat("hh:mm a", locale)
        val date = Date(unixTime * 1000L)
        return sdf.format(date)
    }

    /**
     * Returns a weather icon resource ID based on the current hour and main weather condition.
     * @param context application context for accessing resources.
     * @param mainCondition primary weather condition (e.g., "Rain", "Clear").
     * @return drawable resource ID of the appropriate weather icon.
     */
    fun getWeatherIconRes(context: Context, mainCondition: String?): Int {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY) // Always 0–23
        val condition = mainCondition?.lowercase(Locale.getDefault()) ?: "clear"

        return when {
            // Rainy condition (any time)
            condition.contains("rain") -> R.drawable.ic_rain

            // Nighttime (6 PM – 6 AM)
            hour >= 18 || hour < 6 -> R.drawable.ic_moon

            // Default - clear/sunny day
            else -> R.drawable.ic_sun
        }
    }

    /**
     * Formats a temperature value with degree Celsius (e.g., "28°C").
     * @param temp temperature value as Double.
     * @return formatted temperature string.
     */
    fun formatTemperature(temp: Double): String {
        return "${temp.toInt()}°C"
    }
}