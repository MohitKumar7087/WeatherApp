package com.mohit.weatherapp.ui.signup

import com.mohit.weatherapp.data.repository.AuthRepository
import javax.inject.Inject

/**
 * Use case for registering a new user.
 * Acts as a middle layer between ViewModel and Repository following Clean Architecture.
 */
class RegisterUseCase @Inject constructor(
    private val repository: AuthRepository  // Repository handling authentication API calls
) {

    /**
     * Executes the user registration request.
     *
     * @param email User's email ID.
     * @param password User's password.
     * @return Result from [AuthRepository.registerUser].
     */
    suspend operator fun invoke(email: String, password: String) =
        repository.registerUser(email, password)
}
