package com.mrakir43.smartrental.domain.model

data class LandlordStats(
    val totalTenants: Int,
    val activeTenants: Int,
    val totalRevenue: Double,
    val pendingPayments: Int
)
