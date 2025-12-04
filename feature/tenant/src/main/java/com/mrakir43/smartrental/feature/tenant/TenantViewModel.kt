package com.mrakir43.smartrental.feature.tenant

import androidx.lifecycle.viewModelScope
import com.mrakir43.smartrental.core.BaseViewModel
import com.mrakir43.smartrental.domain.model.Tenant
import com.mrakir43.smartrental.domain.usecase.AddTenantUseCase
import com.mrakir43.smartrental.domain.usecase.DeleteTenantUseCase
import com.mrakir43.smartrental.domain.usecase.GetTenantsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

data class TenantState(
    val isLoading: Boolean = false,
    val tenants: List<Tenant> = emptyList(),
    val error: String? = null,
    val isAddTenantSuccess: Boolean = false
)

@HiltViewModel
class TenantViewModel @Inject constructor(
    private val getTenantsUseCase: GetTenantsUseCase,
    private val addTenantUseCase: AddTenantUseCase,
    private val deleteTenantUseCase: DeleteTenantUseCase
) : BaseViewModel<TenantState, Nothing>(TenantState()) {

    init {
        loadTenants()
    }

    private fun loadTenants() {
        viewModelScope.launch {
            updateState { it.copy(isLoading = true) }
            getTenantsUseCase().collect { tenants ->
                updateState { it.copy(isLoading = false, tenants = tenants) }
            }
        }
    }

    fun addTenant(
        name: String,
        email: String,
        phoneNumber: String,
        rentAmount: Double,
        leaseStartDate: Long,
        leaseEndDate: Long
    ) {
        viewModelScope.launch {
            updateState { it.copy(isLoading = true, error = null, isAddTenantSuccess = false) }
            val result = addTenantUseCase(name, email, phoneNumber, rentAmount, leaseStartDate, leaseEndDate)
            result.fold(
                onSuccess = {
                    updateState { it.copy(isLoading = false, isAddTenantSuccess = true) }
                },
                onFailure = { error ->
                    updateState { it.copy(isLoading = false, error = error.message) }
                }
            )
        }
    }

    fun deleteTenant(id: String) {
        viewModelScope.launch {
            deleteTenantUseCase(id)
        }
    }

    fun resetAddTenantSuccess() {
        updateState { it.copy(isAddTenantSuccess = false) }
    }
}
