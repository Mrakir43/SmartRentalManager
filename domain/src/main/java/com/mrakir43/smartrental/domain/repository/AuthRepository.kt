package com.mrakir43.smartrental.domain.repository

import com.mrakir43.smartrental.domain.model.User
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val currentUser: Flow<User?>
    suspend fun login(email: String, password: String): Result<User>
    suspend fun register(email: String, password: String, name: String, role: String): Result<User>
    suspend fun logout()
}
