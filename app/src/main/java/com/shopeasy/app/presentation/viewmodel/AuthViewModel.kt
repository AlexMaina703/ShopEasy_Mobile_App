package com.shopeasy.app.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shopeasy.app.data.local.DataStoreManager
import com.shopeasy.app.domain.model.User
import com.shopeasy.app.domain.usecase.*
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

class AuthViewModel(
    private val registerUseCase: RegisterUseCase,
    private val loginUseCase: LoginUseCase,
    private val socialLoginUseCase: SocialLoginUseCase,
    private val forgotPasswordUseCase: ForgotPasswordUseCase,
    private val resetPasswordUseCase: ResetPasswordUseCase,
    private val logoutUseCase: LogoutUseCase,
    private val dataStore: DataStoreManager
) : ViewModel() {

    val isOnboardingCompleted = dataStore.isOnboardingCompleted
    val token = dataStore.token


    suspend fun checkAuthState(): Boolean {
        val savedToken = token.firstOrNull()
        return !savedToken.isNullOrEmpty()
    }

    var isLoading by mutableStateOf(false)
        private set
    var errorMessage by mutableStateOf<String?>(null)
        private set
    var currentUser by mutableStateOf<User?>(null)
        private set

    private val _authSuccess = MutableSharedFlow<Boolean>()
    val authSuccess = _authSuccess.asSharedFlow()

    fun register(fullName: String, email: String, password: String, phone: String) {
        viewModelScope.launch {
            isLoading = true; errorMessage = null
            registerUseCase(fullName, email, password, phone)
                .onSuccess { currentUser = it.user; _authSuccess.emit(true) }
                .onFailure { errorMessage = it.message }
            isLoading = false
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            isLoading = true; errorMessage = null
            loginUseCase(email, password)
                .onSuccess { currentUser = it.user; _authSuccess.emit(true) }
                .onFailure { errorMessage = it.message }
            isLoading = false
        }
    }

    fun forgotPassword(email: String) {
        viewModelScope.launch {
            isLoading = true; errorMessage = null
            forgotPasswordUseCase(email)
                .onSuccess { _authSuccess.emit(true) }
                .onFailure { errorMessage = it.message }
            isLoading = false
        }
    }

    fun resetPassword(token: String, newPassword: String) {
        viewModelScope.launch {
            isLoading = true; errorMessage = null
            resetPasswordUseCase(token, newPassword)
                .onSuccess { _authSuccess.emit(true) }
                .onFailure { errorMessage = it.message }
            isLoading = false
        }
    }

    fun socialLogin(provider: String, token: String, email: String, fullName: String, providerId: String) {
        viewModelScope.launch {
            isLoading = true; errorMessage = null
            socialLoginUseCase(provider, token, email, fullName, providerId)
                .onSuccess { currentUser = it.user; _authSuccess.emit(true) }
                .onFailure { errorMessage = it.message }
            isLoading = false
        }
    }

    fun clearError() { errorMessage = null }

    fun logout() {
        viewModelScope.launch {
            logoutUseCase()
            currentUser = null
        }
    }
}
