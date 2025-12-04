package com.mrakir43.smartrental.domain.repository

import com.mrakir43.smartrental.domain.model.Payment
import kotlinx.coroutines.flow.Flow

interface FinancialRepository {
    fun getPaymentsForTenant(tenantId: String): Flow<List<Payment>>
    fun getAllPayments(): Flow<List<Payment>>
    suspend fun addPayment(payment: Payment)
    suspend fun updatePaymentStatus(id: String, status: String)
}
