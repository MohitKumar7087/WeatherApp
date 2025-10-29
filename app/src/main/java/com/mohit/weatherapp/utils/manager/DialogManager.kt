package com.mohit.weatherapp.utils.manager

import android.content.Context
import android.graphics.Color
import androidx.appcompat.app.AlertDialog
import com.mohit.weatherapp.R
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Handles the display of customizable alert dialogs across the app.
 *
 * Provides a method to show an [AlertDialog] with optional title,
 * message, and up to three buttons (positive, negative, neutral)
 * each with optional click actions. Dialog UI is styled consistently.
 */
@Singleton
class DialogManager @Inject constructor() {

    /**
     * Displays a customizable alert dialog with the provided parameters.
     *
     * The dialog supports up to three buttons (positive, negative, neutral),
     * each with optional click listeners. The background and button colors
     * are styled consistently using custom resources.
     *
     * @param context Context to create and display the dialog.
     * @param title Optional title text for the dialog. Default is `null`.
     * @param message The main message text for the dialog. Default is `null`.
     * @param positiveButtonText Text for the positive button (required).
     * @param positiveButtonAction Optional lambda executed on positive button click.
     * @param negativeButtonText Optional text for the negative button. Default is `null`.
     * @param negativeButtonAction Optional lambda executed on negative button click.
     * @param neutralButtonText Optional text for the neutral button. Default is `null`.
     * @param neutralButtonAction Optional lambda executed on neutral button click.
     * @param cancelable Whether the dialog can be dismissed by tapping outside or back press. Default is `true`.
     */
    fun showDialog(
        context: Context,
        title: String? = null,
        message: String? = null,
        positiveButtonText: String,
        positiveButtonAction: (() -> Unit)? = null,
        negativeButtonText: String? = null,
        negativeButtonAction: (() -> Unit)? = null,
        neutralButtonText: String? = null,
        neutralButtonAction: (() -> Unit)? = null,
        cancelable: Boolean = true
    ) {
        val builder = AlertDialog.Builder(context)
            .setMessage(message)
            .setCancelable(cancelable)

        // Set title if provided
        title?.let { builder.setTitle(it) }

        // Positive button setup
        builder.setPositiveButton(positiveButtonText) { dialog, _ ->
            positiveButtonAction?.invoke()
            dialog.dismiss()
        }

        // Negative button setup
        negativeButtonText?.let {
            builder.setNegativeButton(it) { dialog, _ ->
                negativeButtonAction?.invoke()
                dialog.dismiss()
            }
        }

        // Neutral button setup
        neutralButtonText?.let {
            builder.setNeutralButton(it) { dialog, _ ->
                neutralButtonAction?.invoke()
                dialog.dismiss()
            }
        }

        // Create and show dialog
        val dialog = builder.create()
        dialog.show()

        // Customize button text colors after dialog is shown
        dialog.getButton(AlertDialog.BUTTON_POSITIVE)?.setTextColor(Color.WHITE)
        dialog.getButton(AlertDialog.BUTTON_NEGATIVE)?.setTextColor(Color.WHITE)
        dialog.getButton(AlertDialog.BUTTON_NEUTRAL)?.setTextColor(Color.WHITE)

        // Apply custom background to dialog
        dialog.window?.setBackgroundDrawableResource(R.drawable.custom_alert_background)
    }
}