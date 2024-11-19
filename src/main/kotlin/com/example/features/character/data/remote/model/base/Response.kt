package com.example.features.character.data.remote.model.base

import com.example.test.common.data.model.base.Info
import kotlinx.serialization.Serializable

@Serializable
data class Response<T>(
    val info: Info? = null,
    val results: List<T>? = null,
    val error: String? = null
)

fun <T> Response<T>.getResultOrThrowException(): List<T> {
    if (results == null) throw Exception(error ?: throw Exception())
    return results
}