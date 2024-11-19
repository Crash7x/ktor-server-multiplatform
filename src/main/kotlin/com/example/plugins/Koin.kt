package com.example.plugins

import com.example.di.*
import com.example.features.auth.di.authModule
import com.example.features.character.di.characterModule
import org.koin.core.context.startKoin

fun configureKoin() {
    startKoin {
        modules(appModule, networkModule, authModule, characterModule)
    }
}