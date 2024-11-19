package com.example.di

import com.example.common.BASE_URL_RICK_AND_MORTY
import de.jensklingenberg.ktorfit.Ktorfit
import io.ktor.client.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json
import org.koin.dsl.module

val networkModule = module {
    single<HttpClient> {
        HttpClient {
            install(ContentNegotiation) {
                json(
                    Json {
                        ignoreUnknownKeys = true
                    }
                )
            }
        }
    }

    single<Ktorfit> {
        Ktorfit.Builder()
            .baseUrl(BASE_URL_RICK_AND_MORTY)
            .httpClient(get<HttpClient>())
            .build()
    }
}