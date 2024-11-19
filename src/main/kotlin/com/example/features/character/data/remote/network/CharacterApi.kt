package com.example.features.character.data.remote.network

import com.example.features.character.data.remote.model.base.Response
import com.example.features.character.data.remote.model.response.CharacterResponse
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.Path

interface CharacterApi {
    @GET("/character")
    suspend fun getAllCharacters(): Response<CharacterResponse>

    @GET("/character/{id}")
    suspend fun getCharacter(@Path("id") id: Int): CharacterResponse
}