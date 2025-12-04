package com.mrakir43.smartrental.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.mrakir43.smartrental.domain.model.Payment
import com.mrakir43.smartrental.domain.model.PaymentStatus
import com.mrakir43.smartrental.domain.model.PaymentType

@Entity(tableName = "payments")
data class PaymentEntity(
    @PrimaryKey val id: String,
    val tenantId: String,
    val amount: Double,
    val date: Long,
    val type: PaymentType,
    val status: PaymentStatus,
    val description: String?
)

fun PaymentEntity.toDomain() = Payment(
    id = id,
    tenantId = tenantId,
    amount = amount,
    date = date,
    type = type,
    status = status,
    description = description
)

fun Payment.toEntity() = PaymentEntity(
    id = id,
    tenantId = tenantId,
    amount = amount,
    date = date,
    type = type,
    status = status,
    description = description
)
