package com.mrakir43.smartrental.feature.financial

import androidx.lifecycle.viewModelScope
import com.mrakir43.smartrental.core.BaseViewModel
import com.mrakir43.smartrental.domain.model.Payment
import com.mrakir43.smartrental.domain.model.PaymentType
import com.mrakir43.smartrental.domain.usecase.AddPaymentUseCase
import com.mrakir43.smartrental.domain.usecase.CalculateBillUseCase
import com.mrakir43.smartrental.domain.usecase.GetPaymentsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

data class FinancialState(
    val isLoading: Boolean = false,
    val payments: List<Payment> = emptyList(),
    val error: String? = null,
    val isPaymentSuccess: Boolean = false,
    val isBillCalculated: Boolean = false
)

@HiltViewModel
class FinancialViewModel @Inject constructor(
    private val getPaymentsUseCase: GetPaymentsUseCase,
    private val addPaymentUseCase: AddPaymentUseCase,
    private val calculateBillUseCase: CalculateBillUseCase
) : BaseViewModel<FinancialState, Nothing>(FinancialState()) {

    init {
        loadPayments()
    }

    private fun loadPayments() {
        viewModelScope.launch {
            updateState { it.copy(isLoading = true) }
            getPaymentsUseCase().collect { payments ->
                updateState { it.copy(isLoading = false, payments = payments) }
            }
        }
    }

    fun addPayment(tenantId: String, amount: Double, type: PaymentType, description: String?) {
        viewModelScope.launch {
            updateState { it.copy(isLoading = true, error = null, isPaymentSuccess = false) }
            val result = addPaymentUseCase(tenantId, amount, type, description)
            result.fold(
                onSuccess = {
                    updateState { it.copy(isLoading = false, isPaymentSuccess = true) }
                },
                onFailure = { error ->
                    updateState { it.copy(isLoading = false, error = error.message) }
                }
            )
        }
    }

    fun calculateBill(tenantId: String, electricityUnits: Double, unitRate: Double) {
        viewModelScope.launch {
            updateState { it.copy(isLoading = true, error = null, isBillCalculated = false) }
            val result = calculateBillUseCase(tenantId, electricityUnits, unitRate)
            result.fold(
                onSuccess = {
                    updateState { it.copy(isLoading = false, isBillCalculated = true) }
                },
                onFailure = { error ->
                    updateState { it.copy(isLoading = false, error = error.message) }
                }
            )
        }
    }

    fun resetSuccessState() {
        updateState { it.copy(isPaymentSuccess = false, isBillCalculated = false) }
    }
}
