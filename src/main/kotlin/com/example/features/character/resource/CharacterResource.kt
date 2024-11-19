package com.example.features.character.resource

import com.example.common.ENDPOINT_CHARACTER
import com.example.features.character.resource.usecase.AllCharacterUseCase
import com.example.features.character.resource.usecase.CharacterUseCase
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.koin.java.KoinJavaComponent.inject

fun Route.characterEndpoint() {
    get(ENDPOINT_CHARACTER) {
        val id = call.parameters["id"]
        val allCharacterUseCase by inject<AllCharacterUseCase>(AllCharacterUseCase::class.java)
        val characterUseCase by inject<CharacterUseCase>(CharacterUseCase::class.java)

        val response = if (id == null) allCharacterUseCase() else characterUseCase(id)
        call.respond(response)
    }
}