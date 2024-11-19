package com.example.features.auth.resource.usecase

import com.example.common.*
import com.example.features.auth.domain.mapper.toUser
import com.example.features.auth.domain.model.signup.request.SignupRequestDto
import com.example.features.auth.domain.repository.AuthRepository
import com.example.features.auth.resource.data.User
import com.example.plugins.generateToken

class SignUpUseCase(private val repository: AuthRepository) {

    suspend operator fun invoke(request: SignupRequestDto): BaseResponse<User> {

        if (request.username.isNullOrEmpty()) return BaseResponse(data = null, error = ERROR_MISSING_USERNAME)
        if (request.email.isNullOrEmpty()) return BaseResponse(data = null, error = ERROR_MISSING_EMAIL)
        if (request.password.isNullOrEmpty()) return BaseResponse(data = null, error = ERROR_MISSING_PASSWORD)

        val savedUser = repository.getUser(request.email)?.toUser()

        return if (savedUser == null) {
            val token = generateToken(signupRequestDto = request)
            BaseResponse(data = repository.insertUser(request = request, token = token), error = null)
        } else {
            BaseResponse(data = null, error = ERROR_USER_EXISTS)
        }
    }
}