package com.mohit.weatherapp.utils.manager

import android.app.Activity
import android.app.Dialog
import android.content.Context
import android.graphics.Color
import android.view.WindowManager
import androidx.core.graphics.drawable.toDrawable
import com.mohit.weatherapp.R
import javax.inject.Inject
import javax.inject.Singleton

/**
 * A utility class for managing a global progress dialog.
 *
 * This class provides methods to show and hide a non-cancelable
 * progress dialog with a custom layout. It uses a singleton pattern
 * to maintain a single dialog instance at any given time.
 */
@Singleton
class ProgressUtils @Inject constructor() {

    /** Holds the current progress dialog instance, or null if not showing */
    private var mProgress: Dialog? = null

    /**
     * Displays a non-cancelable progress dialog with a transparent background.
     *
     * If the context is an Activity that is finishing or destroyed, the method
     * returns immediately. Any existing dialog is dismissed before showing a new one.
     *
     * @param context The Context used to create and display the dialog.
     */
    fun showProgress(context: Context) {
        try {
            if (context is Activity && (context.isFinishing || context.isDestroyed)) return

            hideProgress() // Ensure previous dialog is dismissed before showing a new one

            mProgress = Dialog(context).apply {
                window?.setBackgroundDrawable(Color.TRANSPARENT.toDrawable())
                setContentView(R.layout.custom_progress_dialog)
                setCancelable(false)
            }

            mProgress?.show()
        } catch (e: WindowManager.BadTokenException) {
            e.printStackTrace()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    /**
     * Hides the currently displayed progress dialog, if any.
     *
     * If no dialog is showing, this method does nothing.
     */
    fun hideProgress() {
        try {
            mProgress?.takeIf { it.isShowing }?.dismiss()
        } catch (e: Exception) {
            e.printStackTrace()
        } finally {
            mProgress = null
        }
    }

    /** Indicates whether the progress dialog is currently visible */
    val isShowing: Boolean
        get() = mProgress?.isShowing == true
}