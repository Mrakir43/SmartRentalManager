package com.mrakir43.smartrental.domain.repository

import com.mrakir43.smartrental.domain.model.Tenant
import kotlinx.coroutines.flow.Flow

interface TenantRepository {
    fun getTenants(): Flow<List<Tenant>>
    suspend fun getTenantById(id: String): Tenant?
    suspend fun addTenant(tenant: Tenant)
    suspend fun updateTenant(tenant: Tenant)
    suspend fun deleteTenant(id: String)
}
