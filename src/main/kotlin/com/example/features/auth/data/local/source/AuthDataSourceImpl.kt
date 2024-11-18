package com.example.features.auth.data.local.source

import com.example.features.auth.data.local.dao.UserEntity
import com.example.features.auth.data.local.dao.UserTable
import com.example.features.auth.data.local.source.AuthDataSource

class AuthDataSourceImpl : AuthDataSource {


    override suspend fun insertUser(userEntity: UserEntity): UserEntity {
        UserTable.insertUserEntity(userEntity)
        return userEntity
    }

    override suspend fun findUserByEmail(email: String): UserEntity? =
        UserTable.findUserByEmail(email)
}