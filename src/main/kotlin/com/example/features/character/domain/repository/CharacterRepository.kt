package com.example.features.character.domain.repository

import com.example.features.character.domain.model.Character

interface CharacterRepository {
    suspend fun getAllCharacters(): List<Character>
    suspend fun getCharacter(id: Int): Character
}