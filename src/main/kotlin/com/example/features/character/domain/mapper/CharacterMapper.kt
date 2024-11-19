package com.example.features.character.domain.mapper

import com.example.features.character.data.remote.model.response.CharacterLocationResponse
import com.example.features.character.data.remote.model.response.CharacterResponse
import com.example.features.character.data.remote.model.response.OriginalResponse
import com.example.features.character.domain.model.*


fun CharacterResponse.toCharacter() =
    Character(
        id = id,
        name = name,
        status = Status.getStatus(status),
        species = species,
        type = type,
        gender = Gender.getGender(gender),
        origin = origin.toOriginal(),
        characterLocation = location.toCharacterLocation(),
        image = image,
        episode = episode,
        url = url
    )

private fun CharacterLocationResponse.toCharacterLocation() =
    CharacterLocation(
        name = name,
        url = url
    )

private fun OriginalResponse.toOriginal() =
    Original(
        name = name,
        url = url
    )
