package com.example.features.auth.resource

import com.example.features.auth.resource.data.User

@kotlinx.serialization.Serializable
data class AuthResponseState(
    val data: User? = null,
    val error: HashMap<String, String>? = null
)
