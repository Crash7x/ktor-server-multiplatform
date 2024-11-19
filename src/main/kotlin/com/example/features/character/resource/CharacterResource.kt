package com.example.features.character.resource

import com.example.common.ENDPOINT_ALL_CHARACTERS
import com.example.common.ENDPOINT_CHARACTER
import com.example.features.character.resource.usecase.AllCharacterUseCase
import com.example.features.character.resource.usecase.CharacterUseCase
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.koin.java.KoinJavaComponent.inject

fun Route.characterEndpoint() {
    val allCharacterUseCase by inject<AllCharacterUseCase>(AllCharacterUseCase::class.java)
    val characterUseCase by inject<CharacterUseCase>(CharacterUseCase::class.java)

    get(ENDPOINT_CHARACTER) {
        val id = call.parameters["id"].toString()
        call.respond(characterUseCase(id))
    }

    get(ENDPOINT_ALL_CHARACTERS) {
        call.respond(allCharacterUseCase())
    }
}