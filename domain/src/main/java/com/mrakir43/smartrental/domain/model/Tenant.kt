package com.mrakir43.smartrental.domain.model

data class Tenant(
    val id: String,
    val name: String,
    val email: String,
    val phoneNumber: String,
    val leaseStartDate: Long,
    val leaseEndDate: Long,
    val rentAmount: Double,
    val isActive: Boolean = true
)
