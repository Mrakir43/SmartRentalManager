package com.mrakir43.smartrental.data.di

import com.mrakir43.smartrental.data.repository.AuthRepositoryImpl
import com.mrakir43.smartrental.data.repository.FinancialRepositoryImpl
import com.mrakir43.smartrental.data.repository.TenantRepositoryImpl
import com.mrakir43.smartrental.domain.repository.AuthRepository
import com.mrakir43.smartrental.domain.repository.FinancialRepository
import com.mrakir43.smartrental.domain.repository.TenantRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindTenantRepository(
        impl: TenantRepositoryImpl
    ): TenantRepository

    @Binds
    abstract fun bindFinancialRepository(
        impl: FinancialRepositoryImpl
    ): FinancialRepository

    @Binds
    abstract fun bindAuthRepository(
        impl: AuthRepositoryImpl
    ): AuthRepository
}
