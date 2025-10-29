package com.mohit.weatherapp.ui.login

import com.mohit.weatherapp.data.repository.AuthRepository
import javax.inject.Inject

/**
 * Use case responsible for handling user login operations.
 *
 * Acts as an intermediary between the ViewModel and the repository layer,
 * encapsulating business logic related to authentication.
 */
class LoginUseCase @Inject constructor(
    /** Repository that provides authentication-related data operations. */
    private val repository: AuthRepository
) {

    /**
     * Executes the user login operation.
     *
     * @param email The user’s email address.
     * @param password The user’s password.
     * @return A [Result] containing success or failure of the login request.
     */
    suspend operator fun invoke(email: String, password: String) =
        repository.loginUser(email, password)
}
