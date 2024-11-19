package com.example.features.character.di

import com.example.data.repository.JwtRepository
import com.example.features.character.data.remote.network.CharacterApi
import com.example.features.character.data.remote.source.CharacterDataSource
import com.example.features.character.data.remote.source.CharacterDataSourceImpl
import com.example.features.character.domain.repository.CharacterRepository
import com.example.features.character.domain.repository.CharacterRepositoryImpl
import com.example.features.character.resource.usecase.AllCharacterUseCase
import com.example.features.character.resource.usecase.CharacterUseCase
import de.jensklingenberg.ktorfit.Ktorfit
import org.koin.dsl.module
import ru.chat.data.repository.JwtRepositoryImpl

val characterModule = module {
    single<CharacterDataSource> {
        CharacterDataSourceImpl(get())
    }

    single<CharacterApi> {
        get<Ktorfit>().create()
    }

    single<CharacterRepository> {
        CharacterRepositoryImpl(get())
    }

    single<JwtRepository> {
        JwtRepositoryImpl()
    }

    single { CharacterUseCase(get()) }
    single { AllCharacterUseCase(get()) }
}