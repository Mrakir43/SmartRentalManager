package com.mrakir43.smartrental.feature.dashboard

import androidx.lifecycle.viewModelScope
import com.mrakir43.smartrental.core.BaseViewModel
import com.mrakir43.smartrental.domain.model.LandlordStats
import com.mrakir43.smartrental.domain.model.User
import com.mrakir43.smartrental.domain.usecase.GetCurrentUserUseCase
import com.mrakir43.smartrental.domain.usecase.GetLandlordStatsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DashboardState(
    val isLoading: Boolean = false,
    val user: User? = null,
    val landlordStats: LandlordStats? = null,
    val error: String? = null
)

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val getCurrentUserUseCase: GetCurrentUserUseCase,
    private val getLandlordStatsUseCase: GetLandlordStatsUseCase
) : BaseViewModel<DashboardState, Nothing>(DashboardState()) {

    init {
        loadCurrentUser()
    }

    private fun loadCurrentUser() {
        viewModelScope.launch {
            getCurrentUserUseCase().collect { user ->
                updateState { it.copy(user = user) }
                if (user?.role?.name == "LANDLORD") {
                    loadLandlordStats()
                }
            }
        }
    }

    private fun loadLandlordStats() {
        viewModelScope.launch {
            getLandlordStatsUseCase().collect { stats ->
                updateState { it.copy(landlordStats = stats) }
            }
        }
    }
}
