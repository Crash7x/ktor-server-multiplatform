package com.example.features.character.resource.usecase

import com.example.common.BaseResponse
import com.example.common.toMessage
import com.example.features.character.domain.model.Character
import com.example.features.character.domain.repository.CharacterRepository

class AllCharacterUseCase(private val repository: CharacterRepository) {

    suspend operator fun invoke(): BaseResponse<List<Character>> =
        try {
           val data = repository.getAllCharacters()
            BaseResponse(data)
        } catch (e: Exception) {
           BaseResponse(null, e.toMessage())
        }
}