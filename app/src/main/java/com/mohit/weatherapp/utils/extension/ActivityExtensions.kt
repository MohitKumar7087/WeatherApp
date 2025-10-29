package com.mohit.weatherapp.utils.extension

import android.app.Activity
import android.content.Context
import android.content.Intent

/**
 * Launches an activity from the current [Context] with optional extras, flags, and finishing the current activity.
 *
 * This is a generic utility function to simplify starting activities in Android, replacing repetitive
 * Intent creation and configuration code.
 *
 * @param T The target Activity class type.
 * @param clazz The [Class] of the Activity to launch.
 * @param extras Optional [Map] of key-value pairs to add as extras in the Intent.
 *               Supported types: String, Int, Boolean, Long, Float, Double.
 * @param clearTask If true, adds [Intent.FLAG_ACTIVITY_CLEAR_TASK] to the Intent.
 *                  Typically used with `newTask = true` to clear the back stack.
 * @param newTask If true, adds [Intent.FLAG_ACTIVITY_NEW_TASK] to the Intent.
 * @param finishCurrent If true and called from an Activity, finishes the current activity after starting the new one.
 *
 * @throws IllegalArgumentException If a value in `extras` is of an unsupported type.
 */
fun <T> Context.launchActivity(
    clazz: Class<T>,
    extras: Map<String, Any>? = null,
    clearTask: Boolean = false,
    newTask: Boolean = false,
    finishCurrent: Boolean = false
) {
    val intent = Intent(this, clazz)

    // Add extras if provided
    extras?.forEach { (key, value) ->
        when (value) {
            is String -> intent.putExtra(key, value)
            is Int -> intent.putExtra(key, value)
            is Boolean -> intent.putExtra(key, value)
            is Long -> intent.putExtra(key, value)
            is Float -> intent.putExtra(key, value)
            is Double -> intent.putExtra(key, value)
            else -> throw IllegalArgumentException("Unsupported extra type for key: $key")
        }
    }

    // Add flags if needed
    if (clearTask || newTask) {
        var flags = 0
        if (clearTask) flags = flags or Intent.FLAG_ACTIVITY_CLEAR_TASK
        if (newTask) flags = flags or Intent.FLAG_ACTIVITY_NEW_TASK
        intent.flags = flags
    }

    this.startActivity(intent)

    // Finish current activity if called from Activity
    if (finishCurrent && this is Activity) {
        this.finish()
    }
}
