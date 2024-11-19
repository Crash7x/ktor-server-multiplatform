package com.example.features.character.domain.model

@kotlinx.serialization.Serializable
data class CharacterLocation(
    val name: String,
    val url: String
)