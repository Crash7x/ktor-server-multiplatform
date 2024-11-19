package com.example.features.character.data.remote.source

import com.example.features.character.data.remote.model.base.Response
import com.example.features.character.data.remote.model.response.CharacterResponse
import com.example.features.character.data.remote.network.CharacterApi

class CharacterDataSourceImpl(
    private val characterApi: CharacterApi
) : CharacterDataSource {

    override suspend fun getAllCharacters(): Response<CharacterResponse> =
        characterApi.getAllCharacters()

    override suspend fun getCharacter(id: Int): CharacterResponse =
        characterApi.getCharacter(id)
}