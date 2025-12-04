package com.mrakir43.smartrental

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mrakir43.smartrental.feature.auth.LoginScreen
import com.mrakir43.smartrental.feature.auth.RegisterScreen
import com.mrakir43.smartrental.feature.tenant.AddTenantScreen
import com.mrakir43.smartrental.feature.tenant.TenantListScreen
import com.mrakir43.smartrental.feature.financial.InvoiceGeneratorScreen
import com.mrakir43.smartrental.feature.financial.PaymentHistoryScreen
import com.mrakir43.smartrental.feature.dashboard.DashboardScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SmartRentalTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                onNavigateToRegister = { navController.navigate("register") },
                onLoginSuccess = {
                    navController.navigate("dashboard") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }
        composable("register") {
            RegisterScreen(
                onNavigateToLogin = { navController.popBackStack() },
                onRegisterSuccess = {
                    navController.navigate("dashboard") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }
        composable("dashboard") {
            DashboardScreen(
                onNavigateToTenants = { navController.navigate("tenant_list") },
                onNavigateToPayments = { navController.navigate("payment_history") }
            )
        }
        composable("tenant_list") {
            TenantListScreen(
                onNavigateToAddTenant = { navController.navigate("add_tenant") },
                onNavigateToInvoice = { tenantId -> navController.navigate("generate_invoice/$tenantId") }
            )
        }
        composable("add_tenant") {
            AddTenantScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable("payment_history") {
            PaymentHistoryScreen()
        }
        composable("generate_invoice/{tenantId}") { backStackEntry ->
            val tenantId = backStackEntry.arguments?.getString("tenantId") ?: return@composable
            InvoiceGeneratorScreen(
                tenantId = tenantId,
                onInvoiceGenerated = { navController.popBackStack() }
            )
        }
    }
}

@Composable
fun SmartRentalTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        content = content
    )
}
