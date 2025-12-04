package com.mrakir43.smartrental.domain.repository

import com.mrakir43.smartrental.domain.model.MaintenanceRequest
import kotlinx.coroutines.flow.Flow

interface MaintenanceRepository {
    fun getRequestsForTenant(tenantId: String): Flow<List<MaintenanceRequest>>
    fun getAllRequests(): Flow<List<MaintenanceRequest>>
    suspend fun createRequest(request: MaintenanceRequest)
    suspend fun updateRequestStatus(id: String, status: String)
    suspend fun assignContractor(requestId: String, contractorId: String)
}
