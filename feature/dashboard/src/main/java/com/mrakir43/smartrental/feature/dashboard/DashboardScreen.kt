package com.mrakir43.smartrental.feature.dashboard

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import com.mrakir43.smartrental.domain.model.UserRole

@Composable
fun DashboardScreen(
    onNavigateToTenants: () -> Unit,
    onNavigateToPayments: () -> Unit,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    if (state.user?.role == UserRole.LANDLORD) {
        LandlordDashboardScreen(
            onNavigateToTenants = onNavigateToTenants,
            onNavigateToPayments = onNavigateToPayments,
            viewModel = viewModel
        )
    } else {
        TenantDashboardScreen(viewModel = viewModel)
    }
}
