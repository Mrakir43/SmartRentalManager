package com.mrakir43.smartrental.domain.model

data class Payment(
    val id: String,
    val tenantId: String,
    val amount: Double,
    val date: Long,
    val type: PaymentType,
    val status: PaymentStatus,
    val description: String? = null
)

enum class PaymentType {
    RENT,
    ELECTRICITY,
    SERVICE_CHARGE,
    OTHER
}

enum class PaymentStatus {
    PENDING,
    COMPLETED,
    FAILED
}
