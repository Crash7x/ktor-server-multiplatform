package com.example.common

@kotlinx.serialization.Serializable
data class BaseResponse<T>(
    val data: T? = null,
    val error: HashMap<String, String>? = null
)
