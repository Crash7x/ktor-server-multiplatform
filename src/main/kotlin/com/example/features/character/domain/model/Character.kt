package com.example.features.character.domain.model

@kotlinx.serialization.Serializable
data class Character(
    val id: Int,
    val name: String,
    val status: Status,
    val species: String,
    val type: String,
    val gender: Gender,
    val origin: Original,
    val characterLocation: CharacterLocation,
    val image: String,
    val episode: List<String>,
    val url: String
)