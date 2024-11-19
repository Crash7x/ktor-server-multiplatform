package com.example.features.auth.resource.usecase

import com.example.common.BaseResponse
import com.example.common.ERROR_INVALID_CREDENTIALS
import com.example.common.ERROR_MISSING_EMAIL
import com.example.common.ERROR_MISSING_PASSWORD
import com.example.features.auth.domain.mapper.toUser
import com.example.features.auth.domain.model.login.request.LoginRequestDto
import com.example.features.auth.domain.repository.AuthRepository
import com.example.features.auth.resource.data.User
import com.example.plugins.generateToken

class LoginUseCase(private val repository: AuthRepository) {

    suspend operator fun invoke(request: LoginRequestDto): BaseResponse<User> {

        if (request.email.isNullOrEmpty()) return BaseResponse(data = null, error = ERROR_MISSING_EMAIL)
        if (request.password.isNullOrEmpty()) return BaseResponse(data = null, error = ERROR_MISSING_PASSWORD)

        val savedUser = repository.getUser(request.email)

        return if (savedUser?.email.equals(request.email) && savedUser?.password.equals(request.password)) {
            val token = generateToken(loginRequestDto = request)
            BaseResponse(data = savedUser?.toUser()?.copy(token = token), error = null)
        } else {
            BaseResponse(data = null, error = ERROR_INVALID_CREDENTIALS)
        }
    }
}