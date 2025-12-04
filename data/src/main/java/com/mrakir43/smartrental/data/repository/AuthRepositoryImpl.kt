package com.mrakir43.smartrental.data.repository

import com.mrakir43.smartrental.data.local.dao.UserDao
import com.mrakir43.smartrental.data.local.entity.UserEntity
import com.mrakir43.smartrental.data.local.entity.toDomain
import com.mrakir43.smartrental.data.local.entity.toEntity
import com.mrakir43.smartrental.domain.model.User
import com.mrakir43.smartrental.domain.model.UserRole
import com.mrakir43.smartrental.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val userDao: UserDao
) : AuthRepository {

    override val currentUser: Flow<User?> = userDao.getCurrentUser().map { it?.toDomain() }

    override suspend fun login(email: String, password: String): Result<User> {
        // In a real app, this would make a network call.
        // For this local-first version, we'll check if the user exists in the local DB.
        // We are ignoring password check for simplicity in this local demo as we don't store hashed passwords yet.
        val userEntity = userDao.getUserByEmail(email)
        return if (userEntity != null) {
            Result.success(userEntity.toDomain())
        } else {
            Result.failure(Exception("User not found"))
        }
    }

    override suspend fun register(email: String, password: String, name: String, role: String): Result<User> {
        val existingUser = userDao.getUserByEmail(email)
        if (existingUser != null) {
            return Result.failure(Exception("User already exists"))
        }

        val newUser = User(
            id = UUID.randomUUID().toString(),
            email = email,
            name = name,
            role = UserRole.valueOf(role)
        )
        userDao.insertUser(newUser.toEntity())
        return Result.success(newUser)
    }

    override suspend fun logout() {
        // For local-only auth where we just track "current user" via a single row or similar,
        // we might clear the table or handle session differently.
        // But since our DAO gets "LIMIT 1", we effectively have one active user.
        // To "logout", we could clear the users table.
        userDao.clearUsers()
    }
}
