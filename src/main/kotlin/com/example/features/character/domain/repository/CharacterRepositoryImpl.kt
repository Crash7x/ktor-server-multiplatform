package com.example.features.character.domain.repository

import com.example.features.character.data.remote.source.CharacterDataSource
import com.example.features.character.domain.mapper.toCharacter
import com.example.features.character.domain.model.Character

class CharacterRepositoryImpl(private val datasource: CharacterDataSource) : CharacterRepository {

    override suspend fun getAllCharacters(): List<Character> =
        kotlin.runCatching { datasource.getAllCharacters() }
            .map { response -> response.results?.map { it.toCharacter() } ?: emptyList() }
            .getOrThrow()

    override suspend fun getCharacter(id: Int): Character =
           kotlin.runCatching { datasource.getCharacter(id) }
            .map { response -> response.toCharacter() }
            .getOrThrow()

}