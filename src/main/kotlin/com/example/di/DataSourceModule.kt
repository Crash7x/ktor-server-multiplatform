package com.example.di

import com.example.features.auth.data.local.source.AuthDataSource
import com.example.features.auth.data.local.source.AuthDataSourceImpl
import org.koin.dsl.module

/**
 * Data source module
 * Configuring local data sources dependencies injection
 */
val dataSourceModule = module {
    single<AuthDataSource> {
        AuthDataSourceImpl()
    }
}