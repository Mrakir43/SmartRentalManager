package com.mrakir43.smartrental.feature.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LandlordDashboardScreen(
    onNavigateToTenants: () -> Unit,
    onNavigateToPayments: () -> Unit,
    viewModel: DashboardViewModel
) {
    val state by viewModel.state.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(text = "Landlord Dashboard", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(24.dp))

        state.landlordStats?.let { stats ->
            StatsCard("Total Tenants", stats.totalTenants.toString())
            Spacer(modifier = Modifier.height(8.dp))
            StatsCard("Active Tenants", stats.activeTenants.toString())
            Spacer(modifier = Modifier.height(8.dp))
            StatsCard("Total Revenue", "$${stats.totalRevenue}")
            Spacer(modifier = Modifier.height(8.dp))
            StatsCard("Pending Payments", stats.pendingPayments.toString())
        }

        Spacer(modifier = Modifier.height(32.dp))
        Text(text = "Quick Actions", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onNavigateToTenants,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Manage Tenants")
        }
        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = onNavigateToPayments,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("View Payment History")
        }
    }
}

@Composable
fun StatsCard(title: String, value: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, style = MaterialTheme.typography.labelMedium)
            Text(text = value, style = MaterialTheme.typography.headlineSmall)
        }
    }
}
