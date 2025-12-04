package com.mrakir43.smartrental.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.mrakir43.smartrental.domain.model.User
import com.mrakir43.smartrental.domain.model.UserRole

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: String,
    val email: String,
    val name: String,
    val role: UserRole
)

fun UserEntity.toDomain() = User(
    id = id,
    email = email,
    name = name,
    role = role
)

fun User.toEntity() = UserEntity(
    id = id,
    email = email,
    name = name,
    role = role
)
