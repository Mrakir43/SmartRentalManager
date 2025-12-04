package com.mrakir43.smartrental.domain.usecase

import com.mrakir43.smartrental.domain.model.User
import com.mrakir43.smartrental.domain.repository.AuthRepository
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String, name: String, role: String): Result<User> {
        if (email.isBlank() || password.isBlank() || name.isBlank()) {
            return Result.failure(IllegalArgumentException("All fields are required"))
        }
        return repository.register(email, password, name, role)
    }
}
