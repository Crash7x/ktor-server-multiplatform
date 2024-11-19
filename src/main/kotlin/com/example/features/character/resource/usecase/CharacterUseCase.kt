package com.example.features.character.resource.usecase

import com.example.common.BaseResponse
import com.example.common.toMessage
import com.example.features.character.domain.model.Character
import com.example.features.character.domain.repository.CharacterRepository

class CharacterUseCase(private val repository: CharacterRepository) {

    suspend operator fun invoke(id: String): BaseResponse<Character> =
        try {
            val data = repository.getCharacter(id.toInt())
            BaseResponse(data)
        } catch (e: Exception) {
            BaseResponse(null, e.toMessage())
        }
}