package com.mrakir43.smartrental.feature.tenant

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TenantListScreen(
    onNavigateToAddTenant: () -> Unit,
    onNavigateToInvoice: (String) -> Unit,
    viewModel: TenantViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Tenants") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onNavigateToAddTenant) {
                Icon(Icons.Default.Add, contentDescription = "Add Tenant")
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues).fillMaxSize()) {
            if (state.isLoading && state.tenants.isEmpty()) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else if (state.tenants.isEmpty()) {
                Text(
                    text = "No tenants found.",
                    modifier = Modifier.align(Alignment.Center)
                )
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(state.tenants) { tenant ->
                        TenantItem(
                            tenant = tenant,
                            onDelete = { viewModel.deleteTenant(tenant.id) },
                            onGenerateInvoice = { onNavigateToInvoice(tenant.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun TenantItem(
    tenant: com.mrakir43.smartrental.domain.model.Tenant,
    onDelete: () -> Unit,
    onGenerateInvoice: () -> Unit
) {
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(text = tenant.name, style = MaterialTheme.typography.titleMedium)
                Text(text = tenant.email, style = MaterialTheme.typography.bodyMedium)
                Text(text = "Rent: $${tenant.rentAmount}", style = MaterialTheme.typography.bodySmall)
            }
            Row {
                IconButton(onClick = onGenerateInvoice) {
                    Icon(Icons.Default.Receipt, contentDescription = "Generate Invoice")
                }
                IconButton(onClick = onDelete) {
                    Icon(Icons.Default.Delete, contentDescription = "Delete Tenant")
                }
            }
        }
    }
}
