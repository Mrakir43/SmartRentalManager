package com.mrakir43.smartrental.domain.usecase

import com.mrakir43.smartrental.domain.model.Tenant
import com.mrakir43.smartrental.domain.repository.TenantRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTenantsUseCase @Inject constructor(
    private val repository: TenantRepository
) {
    operator fun invoke(): Flow<List<Tenant>> {
        return repository.getTenants()
    }
}
