package com.shopeasy.app.domain.repository

import com.shopeasy.app.domain.model.*

interface AuthRepository {
    suspend fun validateToken(): Result<User>
    suspend fun register(request: RegisterRequest): Result<BaseResponse<Any>>
    suspend fun login(request: LoginRequest): Result<BaseResponse<Any>>
    suspend fun socialLogin(request: SocialLoginRequest): Result<BaseResponse<Any>>
    suspend fun forgotPassword(request: ForgotPasswordRequest): Result<BaseResponse<Any>>
    suspend fun resetPassword(request: ResetPasswordRequest): Result<BaseResponse<Any>>
    suspend fun loadToken()
    suspend fun logout()
    suspend fun isLoggedIn(): Boolean
}
