package com.example.features.character.domain.model

import io.ktor.server.plugins.*

enum class Status(val value: String) {
    ALIVE("Alive"),
    DEAD("Dead"),
    UNKNOWN("unknown");

    companion object {
        fun getStatus(value: String) =
            when (value) {
                ALIVE.value -> ALIVE
                DEAD.value -> DEAD
                UNKNOWN.value -> UNKNOWN
                else -> throw NotFoundException("Not found status: $value")
            }
    }
}