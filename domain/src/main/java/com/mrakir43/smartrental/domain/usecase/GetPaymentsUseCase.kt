package com.mrakir43.smartrental.domain.usecase

import com.mrakir43.smartrental.domain.model.Payment
import com.mrakir43.smartrental.domain.repository.FinancialRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetPaymentsUseCase @Inject constructor(
    private val repository: FinancialRepository
) {
    operator fun invoke(tenantId: String? = null): Flow<List<Payment>> {
        return if (tenantId != null) {
            repository.getPaymentsForTenant(tenantId)
        } else {
            repository.getAllPayments()
        }
    }
}
