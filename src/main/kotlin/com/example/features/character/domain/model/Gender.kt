package com.example.features.character.domain.model

import io.ktor.server.plugins.*

enum class Gender(val value: String) {
    FEMALE("Female"),
    MALE("Male"),
    GENDERLESS("Genderless"),
    UNKNOWN("unknown");

    companion object {
        fun getGender(value: String) =
            when (value) {
                FEMALE.value -> FEMALE
                MALE.value -> MALE
                GENDERLESS.value -> GENDERLESS
                UNKNOWN.value -> UNKNOWN
                else -> throw NotFoundException("Not found gender: $value")
            }
    }
}