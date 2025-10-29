package com.sardartravels.utils.extension

import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.util.Patterns
import android.view.View
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.core.widget.doAfterTextChanged
import com.google.android.material.snackbar.Snackbar
import com.mohit.weatherapp.R

/**
 * Shows a [Toast] message on the screen.
 *
 * @param message The text to display.
 * @param duration Duration of the Toast. Defaults to [Toast.LENGTH_SHORT].
 */
fun Context.showToast(message: String, duration: Int = Toast.LENGTH_SHORT) {
    Toast.makeText(this, message, duration).show()
}

/**
 * Provides signup input validation for email, password, and confirm password fields.
 */
object SignupValidator {
    /**
     * Validates email, password, and confirm password fields.
     * @param context to access string resources.
     * @param email user's email input.
     * @param password user's password input.
     * @param confirmPassword user's confirm password input.
     * @return [SignupValidationResult] containing field-specific validation messages.
     */
    fun validate(
        context: Context,
        email: String,
        password: String,
        confirmPassword: String
    ): SignupValidationResult {
        val emailError = when {
            email.isBlank() -> context.getString(R.string.please_enter_email)
            !Patterns.EMAIL_ADDRESS.matcher(email)
                .matches() -> context.getString(R.string.enter_valid_email)

            else -> null
        }

        val passwordError = when {
            password.isBlank() -> context.getString(R.string.please_enter_password)
            password.length < 6 -> context.getString(R.string.password_too_short)
            else -> null
        }

        val confirmPasswordError = when {
            confirmPassword.isBlank() -> context.getString(R.string.please_enter_confirm_password)
            confirmPassword != password -> context.getString(R.string.password_mismatch)
            else -> null
        }

        return SignupValidationResult(emailError, passwordError, confirmPasswordError)
    }
}

/** Validation result for signup screen */
data class SignupValidationResult(
    val emailError: String? = null,
    val passwordError: String? = null,
    val confirmPasswordError: String? = null
) {
    val isValid: Boolean
        get() = emailError == null && passwordError == null && confirmPasswordError == null
}

/**
 * Holds validation error messages for login input fields.
 *
 * @property emailError Error message for email field, or null if valid.
 * @property passwordError Error message for password field, or null if valid.
 */
data class LoginValidationResult(
    val emailError: String? = null,
    val passwordError: String? = null
) {
    /** Returns true if all fields are valid. */
    val isValid: Boolean
        get() = emailError == null && passwordError == null
}

/**
 * Provides login input validation for email and password fields.
 */
object LoginValidator {

    /**
     * Validates email and password inputs for login.
     *
     * @param context Context to access string resources.
     * @param email User's email input.
     * @param password User's password input.
     * @return [LoginValidationResult] containing any field-specific error messages.
     */
    fun validate(context: Context, email: String, password: String): LoginValidationResult {
        val emailError = when {
            email.isBlank() -> context.getString(R.string.please_enter_email)
            !Patterns.EMAIL_ADDRESS.matcher(email)
                .matches() -> context.getString(R.string.enter_valid_email)

            else -> null
        }

        val passwordError = if (password.isBlank()) {
            context.getString(R.string.please_enter_password)
        } else null

        return LoginValidationResult(emailError, passwordError)
    }
}

/**
 * Simplifies setting a text change listener on an [EditText].
 *
 * The [action] lambda is invoked with the updated text after each change.
 *
 * @param action Lambda to handle the updated text as a [String].
 */
fun EditText.setOnTextChanged(action: (String) -> Unit) {
    this.doAfterTextChanged {
        action(it?.toString().orEmpty())
    }
}

/**
 * Displays a red snackbar with bold white text for error messages.
 * @param message message text to display.
 * @param length snackbar display duration, defaults to [Snackbar.LENGTH_LONG].
 */
fun View.showErrorSnackbar(message: String, length: Int = Snackbar.LENGTH_LONG) {
    val snackbar = Snackbar.make(this, message, length)
    snackbar.setBackgroundTint(Color.RED)
    val textView =
        snackbar.view.findViewById<TextView>(com.google.android.material.R.id.snackbar_text)
    textView.setTextColor(Color.WHITE)
    textView.setTypeface(textView.typeface, Typeface.BOLD)
    snackbar.show()
}