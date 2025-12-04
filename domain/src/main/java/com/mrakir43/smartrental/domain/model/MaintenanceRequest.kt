package com.mrakir43.smartrental.domain.model

data class MaintenanceRequest(
    val id: String,
    val tenantId: String,
    val title: String,
    val description: String,
    val status: MaintenanceStatus,
    val dateReported: Long,
    val assignedContractorId: String? = null,
    val imageUrls: List<String> = emptyList()
)

enum class MaintenanceStatus {
    OPEN,
    IN_PROGRESS,
    RESOLVED,
    CLOSED
}
