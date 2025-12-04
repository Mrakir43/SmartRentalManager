package com.mrakir43.smartrental.feature.financial

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.mrakir43.smartrental.domain.model.Payment
import com.mrakir43.smartrental.domain.model.PaymentStatus
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun PaymentHistoryScreen(
    viewModel: FinancialViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "Payment History", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        if (state.isLoading && state.payments.isEmpty()) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
        } else if (state.payments.isEmpty()) {
            Text(
                text = "No payments found.",
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(state.payments) { payment ->
                    PaymentItem(payment = payment)
                }
            }
        }
    }
}

@Composable
fun PaymentItem(payment: Payment) {
    val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
    val dateStr = dateFormat.format(Date(payment.date))

    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = payment.type.name, style = MaterialTheme.typography.titleMedium)
                Text(
                    text = "$${payment.amount}",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = dateStr, style = MaterialTheme.typography.bodySmall)
            if (!payment.description.isNullOrBlank()) {
                Text(text = payment.description, style = MaterialTheme.typography.bodyMedium)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = payment.status.name,
                style = MaterialTheme.typography.labelMedium,
                color = if (payment.status == PaymentStatus.COMPLETED) Color.Green else Color.Red
            )
        }
    }
}
