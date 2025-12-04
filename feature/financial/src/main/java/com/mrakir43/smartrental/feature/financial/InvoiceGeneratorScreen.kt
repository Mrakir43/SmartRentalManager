package com.mrakir43.smartrental.feature.financial

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun InvoiceGeneratorScreen(
    tenantId: String,
    onInvoiceGenerated: () -> Unit,
    viewModel: FinancialViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    var electricityUnits by remember { mutableStateOf("") }
    var unitRate by remember { mutableStateOf("10.0") } // Default rate

    LaunchedEffect(state.isBillCalculated) {
        if (state.isBillCalculated) {
            viewModel.resetSuccessState()
            onInvoiceGenerated()
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "Generate Monthly Invoice", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = electricityUnits,
            onValueChange = { electricityUnits = it },
            label = { Text("Electricity Units Used") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = unitRate,
            onValueChange = { unitRate = it },
            label = { Text("Rate per Unit") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        if (state.isLoading) {
            CircularProgressIndicator()
        } else {
            Button(
                onClick = {
                    val units = electricityUnits.toDoubleOrNull() ?: 0.0
                    val rate = unitRate.toDoubleOrNull() ?: 0.0
                    viewModel.calculateBill(tenantId, units, rate)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Generate Invoice")
            }
        }

        if (state.error != null) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = state.error!!, color = MaterialTheme.colorScheme.error)
        }
    }
}
