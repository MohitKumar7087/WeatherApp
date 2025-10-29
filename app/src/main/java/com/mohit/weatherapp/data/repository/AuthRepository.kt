package com.mohit.weatherapp.data.repository

import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Repository for managing Firebase authentication operations.
 *
 * @property firebaseAuth Firebase authentication instance.
 */
@Singleton
class AuthRepository @Inject constructor(
    private val firebaseAuth: FirebaseAuth
) {

    /**
     * Logs in a user with the given credentials.
     *
     * @param email User's email address.
     * @param password User's password.
     * @return [Result] containing success or failure.
     */
    suspend fun loginUser(email: String, password: String): Result<Unit> = try {
        firebaseAuth.signInWithEmailAndPassword(email, password).await()
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }

    /**
     * Registers a new user with the given credentials.
     *
     * @param email New user's email address.
     * @param password New user's password.
     * @return [Result] containing success or failure.
     */
    suspend fun registerUser(email: String, password: String): Result<Unit> = try {
        firebaseAuth.createUserWithEmailAndPassword(email, password).await()
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }

    /** Logs out the currently authenticated user. */
    fun logoutUser(): Result<Unit> = try {
        firebaseAuth.signOut()
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }

    /** Checks if a user is currently logged in. */
    fun isUserLoggedIn(): Boolean = firebaseAuth.currentUser != null

    /** Returns the currently authenticated user's email, if available. */
    fun getCurrentUserEmail(): String? = firebaseAuth.currentUser?.email
}
