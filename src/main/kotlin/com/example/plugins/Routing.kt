package com.example.plugins

import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.routing.*
import com.example.features.auth.resource.loginEndpoint
import com.example.features.auth.resource.signupEndpoint
import com.example.features.character.resource.characterEndpoint

fun Application.configureRouting() {

    install(Routing) {

        signupEndpoint()
        loginEndpoint()

        authenticate("auth-jwt") {
            characterEndpoint()
        }
    }
}
