package com.example.features.character.data.remote.source

import com.example.features.character.data.remote.model.response.CharacterResponse
import com.example.features.character.data.remote.model.base.Response

interface CharacterDataSource {
    suspend fun getAllCharacters(): Response<CharacterResponse>
    suspend fun getCharacter(id: Int): CharacterResponse
}