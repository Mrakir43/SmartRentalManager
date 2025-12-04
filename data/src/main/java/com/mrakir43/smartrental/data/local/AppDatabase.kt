package com.mrakir43.smartrental.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import com.mrakir43.smartrental.data.local.dao.PaymentDao
import com.mrakir43.smartrental.data.local.dao.TenantDao
import com.mrakir43.smartrental.data.local.dao.UserDao
import com.mrakir43.smartrental.data.local.entity.PaymentEntity
import com.mrakir43.smartrental.data.local.entity.TenantEntity
import com.mrakir43.smartrental.data.local.entity.UserEntity
import com.mrakir43.smartrental.domain.model.PaymentStatus
import com.mrakir43.smartrental.domain.model.PaymentType
import com.mrakir43.smartrental.domain.model.UserRole

@Database(entities = [TenantEntity::class, PaymentEntity::class, UserEntity::class], version = 1)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun tenantDao(): TenantDao
    abstract fun paymentDao(): PaymentDao
    abstract fun userDao(): UserDao
}

class Converters {
    @TypeConverter
    fun fromUserRole(value: UserRole): String = value.name

    @TypeConverter
    fun toUserRole(value: String): UserRole = UserRole.valueOf(value)

    @TypeConverter
    fun fromPaymentType(value: PaymentType): String = value.name

    @TypeConverter
    fun toPaymentType(value: String): PaymentType = PaymentType.valueOf(value)

    @TypeConverter
    fun fromPaymentStatus(value: PaymentStatus): String = value.name

    @TypeConverter
    fun toPaymentStatus(value: String): PaymentStatus = PaymentStatus.valueOf(value)
}
