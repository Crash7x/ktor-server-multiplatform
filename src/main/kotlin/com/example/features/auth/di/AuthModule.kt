package com.example.features.auth.di

import com.example.data.repository.JwtRepository
import com.example.features.auth.data.local.source.AuthDataSource
import com.example.features.auth.data.local.source.AuthDataSourceImpl
import com.example.features.auth.domain.repository.AuthRepository
import com.example.features.auth.domain.repository.AuthRepositoryImpl
import com.example.features.auth.resource.usecase.LoginUseCase
import com.example.features.auth.resource.usecase.SignUpUseCase
import org.koin.dsl.module
import ru.chat.data.repository.JwtRepositoryImpl

val authModule = module {
    single<AuthDataSource> {
        AuthDataSourceImpl()
    }

    single<AuthRepository> {
        AuthRepositoryImpl(get())
    }

    single<JwtRepository> {
        JwtRepositoryImpl()
    }

    single { SignUpUseCase(get()) }
    single { LoginUseCase(get()) }
}