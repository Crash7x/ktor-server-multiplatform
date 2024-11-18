package com.example.features.auth.domain.mapper

import com.example.features.auth.data.local.dao.UserEntity
import com.example.features.auth.domain.model.signup.request.SignupRequestDto
import com.example.features.auth.resource.data.User
import com.example.features.auth.resource.data.UserData

/**
 * This file contains mapper functions to help map values
 * easily through all app's layers.
 */

fun SignupRequestDto.toUserEntity() = UserEntity(
    username = username, email = email, password = password
)

fun UserEntity.toUser() = User(
    token = token,
    user = UserData(
        username = username,
        email = email,
        avatar = avatar
    )
)