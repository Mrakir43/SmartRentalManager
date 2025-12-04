package com.mrakir43.smartrental.domain.usecase

import com.mrakir43.smartrental.domain.model.Payment
import com.mrakir43.smartrental.domain.model.PaymentStatus
import com.mrakir43.smartrental.domain.model.PaymentType
import com.mrakir43.smartrental.domain.repository.FinancialRepository
import java.util.UUID
import javax.inject.Inject

class AddPaymentUseCase @Inject constructor(
    private val repository: FinancialRepository
) {
    suspend operator fun invoke(
        tenantId: String,
        amount: Double,
        type: PaymentType,
        description: String? = null
    ): Result<Unit> {
        if (amount <= 0) {
            return Result.failure(IllegalArgumentException("Amount must be greater than 0"))
        }

        val payment = Payment(
            id = UUID.randomUUID().toString(),
            tenantId = tenantId,
            amount = amount,
            date = System.currentTimeMillis(),
            type = type,
            status = PaymentStatus.PENDING,
            description = description
        )

        return try {
            repository.addPayment(payment)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
