package com.mrakir43.smartrental.domain.usecase

import com.mrakir43.smartrental.domain.model.LandlordStats
import com.mrakir43.smartrental.domain.model.PaymentStatus
import com.mrakir43.smartrental.domain.repository.FinancialRepository
import com.mrakir43.smartrental.domain.repository.TenantRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

class GetLandlordStatsUseCase @Inject constructor(
    private val tenantRepository: TenantRepository,
    private val financialRepository: FinancialRepository
) {
    operator fun invoke(): Flow<LandlordStats> {
        return combine(
            tenantRepository.getTenants(),
            financialRepository.getAllPayments()
        ) { tenants, payments ->
            val totalTenants = tenants.size
            val activeTenants = tenants.count { it.isActive }
            val totalRevenue = payments
                .filter { it.status == PaymentStatus.COMPLETED }
                .sumOf { it.amount }
            val pendingPayments = payments.count { it.status == PaymentStatus.PENDING }

            LandlordStats(
                totalTenants = totalTenants,
                activeTenants = activeTenants,
                totalRevenue = totalRevenue,
                pendingPayments = pendingPayments
            )
        }
    }
}
