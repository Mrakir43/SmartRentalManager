package com.mrakir43.smartrental.domain.model

data class User(
    val id: String,
    val email: String,
    val name: String,
    val role: UserRole
)

enum class UserRole {
    LANDLORD,
    TENANT
}
