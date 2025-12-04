package com.mrakir43.smartrental.data.repository

import com.mrakir43.smartrental.data.local.dao.TenantDao
import com.mrakir43.smartrental.data.local.entity.toDomain
import com.mrakir43.smartrental.data.local.entity.toEntity
import com.mrakir43.smartrental.domain.model.Tenant
import com.mrakir43.smartrental.domain.repository.TenantRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TenantRepositoryImpl @Inject constructor(
    private val dao: TenantDao
) : TenantRepository {
    override fun getTenants(): Flow<List<Tenant>> {
        return dao.getTenants().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun getTenantById(id: String): Tenant? {
        return dao.getTenantById(id)?.toDomain()
    }

    override suspend fun addTenant(tenant: Tenant) {
        dao.insertTenant(tenant.toEntity())
    }

    override suspend fun updateTenant(tenant: Tenant) {
        dao.updateTenant(tenant.toEntity())
    }

    override suspend fun deleteTenant(id: String) {
        dao.deleteTenant(id)
    }
}
