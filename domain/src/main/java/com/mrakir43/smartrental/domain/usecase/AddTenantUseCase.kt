package com.mrakir43.smartrental.domain.usecase

import com.mrakir43.smartrental.domain.model.Tenant
import com.mrakir43.smartrental.domain.repository.TenantRepository
import java.util.UUID
import javax.inject.Inject

class AddTenantUseCase @Inject constructor(
    private val repository: TenantRepository
) {
    suspend operator fun invoke(
        name: String,
        email: String,
        phoneNumber: String,
        rentAmount: Double,
        leaseStartDate: Long,
        leaseEndDate: Long
    ): Result<Unit> {
        if (name.isBlank() || email.isBlank() || phoneNumber.isBlank()) {
            return Result.failure(IllegalArgumentException("All fields are required"))
        }

        val tenant = Tenant(
            id = UUID.randomUUID().toString(),
            name = name,
            email = email,
            phoneNumber = phoneNumber,
            rentAmount = rentAmount,
            leaseStartDate = leaseStartDate,
            leaseEndDate = leaseEndDate,
            isActive = true
        )

        return try {
            repository.addTenant(tenant)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
