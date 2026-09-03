 package com.shopeasy.app.domain.usecase

import com.shopeasy.app.domain.model.*
import com.shopeasy.app.domain.repository.AuthRepository

class RegisterUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(fullName: String, email: String, password: String, phone: String) =
        repository.register(RegisterRequest(fullName, email, password, phone))
}

class LoginUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(email: String, password: String) =
        repository.login(LoginRequest(email, password))
}

class SocialLoginUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(provider: String, token: String, email: String, fullName: String, providerId: String) =
        repository.socialLogin(SocialLoginRequest(provider, token, email, fullName, providerId))
}

class ForgotPasswordUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(email: String) =
        repository.forgotPassword(ForgotPasswordRequest(email))
}

class ResetPasswordUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(token: String, newPassword: String) =
        repository.resetPassword(ResetPasswordRequest(token, newPassword))
}

class LogoutUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke() = repository.logout()
}

class CheckAuthUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke() = repository.isLoggedIn()
}
