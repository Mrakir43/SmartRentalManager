package com.mrakir43.smartrental.domain.usecase

import com.mrakir43.smartrental.domain.repository.TenantRepository
import javax.inject.Inject

class DeleteTenantUseCase @Inject constructor(
    private val repository: TenantRepository
) {
    suspend operator fun invoke(id: String) {
        repository.deleteTenant(id)
    }
}
