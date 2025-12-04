package com.mrakir43.smartrental.domain.usecase

import com.mrakir43.smartrental.domain.model.PaymentType
import com.mrakir43.smartrental.domain.repository.TenantRepository
import javax.inject.Inject

class CalculateBillUseCase @Inject constructor(
    private val tenantRepository: TenantRepository,
    private val addPaymentUseCase: AddPaymentUseCase
) {
    suspend operator fun invoke(tenantId: String, electricityUnits: Double, unitRate: Double): Result<Double> {
        val tenant = tenantRepository.getTenantById(tenantId)
            ?: return Result.failure(Exception("Tenant not found"))

        val rent = tenant.rentAmount
        val electricityCost = electricityUnits * unitRate
        val totalBill = rent + electricityCost

        // Create a pending payment record for this bill
        addPaymentUseCase(
            tenantId = tenantId,
            amount = totalBill,
            type = PaymentType.RENT,
            description = "Monthly Rent ($rent) + Electricity ($electricityCost)"
        )

        return Result.success(totalBill)
    }
}
