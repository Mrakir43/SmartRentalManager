package com.mrakir43.smartrental.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.mrakir43.smartrental.domain.model.Tenant

@Entity(tableName = "tenants")
data class TenantEntity(
    @PrimaryKey val id: String,
    val name: String,
    val email: String,
    val phoneNumber: String,
    val leaseStartDate: Long,
    val leaseEndDate: Long,
    val rentAmount: Double,
    val isActive: Boolean
)

fun TenantEntity.toDomain() = Tenant(
    id = id,
    name = name,
    email = email,
    phoneNumber = phoneNumber,
    leaseStartDate = leaseStartDate,
    leaseEndDate = leaseEndDate,
    rentAmount = rentAmount,
    isActive = isActive
)

fun Tenant.toEntity() = TenantEntity(
    id = id,
    name = name,
    email = email,
    phoneNumber = phoneNumber,
    leaseStartDate = leaseStartDate,
    leaseEndDate = leaseEndDate,
    rentAmount = rentAmount,
    isActive = isActive
)
