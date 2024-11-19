package com.example.features.character.data.remote.model.response

import kotlinx.serialization.Serializable

@Serializable
data class OriginalResponse(
    val name: String,
    val url: String
)