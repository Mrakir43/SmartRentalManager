package com.mrakir43.smartrental.data.repository

import com.mrakir43.smartrental.data.local.dao.PaymentDao
import com.mrakir43.smartrental.data.local.entity.toDomain
import com.mrakir43.smartrental.data.local.entity.toEntity
import com.mrakir43.smartrental.domain.model.Payment
import com.mrakir43.smartrental.domain.repository.FinancialRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class FinancialRepositoryImpl @Inject constructor(
    private val dao: PaymentDao
) : FinancialRepository {
    override fun getPaymentsForTenant(tenantId: String): Flow<List<Payment>> {
        return dao.getPaymentsForTenant(tenantId).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getAllPayments(): Flow<List<Payment>> {
        return dao.getAllPayments().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun addPayment(payment: Payment) {
        dao.insertPayment(payment.toEntity())
    }

    override suspend fun updatePaymentStatus(id: String, status: String) {
        dao.updatePaymentStatus(id, status)
    }
}
