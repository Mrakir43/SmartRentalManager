package com.mrakir43.smartrental.domain.usecase

import com.mrakir43.smartrental.domain.model.User
import com.mrakir43.smartrental.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCurrentUserUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    operator fun invoke(): Flow<User?> {
        return repository.currentUser
    }
}
