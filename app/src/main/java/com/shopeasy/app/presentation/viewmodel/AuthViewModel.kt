package com.shopeasy.app.presentation.viewmodel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shopeasy.app.data.local.DataStoreManager
import com.shopeasy.app.domain.model.User
import com.shopeasy.app.domain.repository.AuthRepository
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
    private val dataStore: DataStoreManager,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val tag = "AuthViewModel"

    // Reactive flows from DataStore
    val isOnboardingCompleted = dataStore.isOnboardingCompleted
    val token = dataStore.token

    // UI state
    var isLoading by mutableStateOf(false)
        private set
    var errorMessage by mutableStateOf<String?>(null)
        private set
    var currentUser by mutableStateOf<User?>(null)
        private set

    // Events
    private val _authSuccess = MutableSharedFlow<Boolean>()
    val authSuccess = _authSuccess.asSharedFlow()

    // ---------- HELPER FUNCTIONS ----------
    suspend fun isOnboardingComplete(): Boolean {
        val result = dataStore.isOnboardingComplete()
        Log.d(tag, "isOnboardingComplete = $result")
        return result
    }
    // Inside AuthViewModel.kt
    suspend fun setOnboardingCompleted() {
        Log.d(tag, "setOnboardingCompleted called")
        dataStore.setOnboardingCompleted()
    }
    suspend fun hasToken(): Boolean {
        val result = authRepository.isLoggedIn()
        Log.d(tag, "hasToken = $result")
        return result
    }

    suspend fun loadToken() {
        Log.d(tag, "loadToken called")
        authRepository.loadToken()
    }

    suspend fun validateTokenAndGetUser(): User? {
        Log.d(tag, "validateTokenAndGetUser called")
        return authRepository.validateToken()
            .onSuccess { user ->
                currentUser = user
                Log.d(tag, "validateTokenAndGetUser success: ${user.email}")
            }
            .onFailure { error ->
                currentUser = null
                Log.e(tag, "validateTokenAndGetUser failed: ${error.message}")
            }
            .getOrNull()
    }

    // ---------- AUTH ACTIONS ----------
    fun register(fullName: String, email: String, password: String, phone: String) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            registerUseCase(fullName, email, password, phone)
                .onSuccess { response ->
                    currentUser = response.user
                    Log.d(tag, "register success")
                    _authSuccess.emit(true)
                }
                .onFailure { error ->
                    errorMessage = error.message
                    Log.e(tag, "register failed", error)
                }
            isLoading = false
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            Log.d(tag, "login called for $email")
            loginUseCase(email, password)
                .onSuccess { response ->
                    currentUser = response.user
                    Log.d(tag, "login success, user: ${response.user?.email}")
                    _authSuccess.emit(true)
                }
                .onFailure { error ->
                    errorMessage = error.message
                    Log.e(tag, "login failed", error)
                }
            isLoading = false
        }
    }

    fun socialLogin(provider: String, token: String, email: String, fullName: String, providerId: String) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            socialLoginUseCase(provider, token, email, fullName, providerId)
                .onSuccess { response ->
                    currentUser = response.user
                    _authSuccess.emit(true)
                }
                .onFailure { errorMessage = it.message }
            isLoading = false
        }
    }

    fun forgotPassword(email: String) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            forgotPasswordUseCase(email)
                .onSuccess { _authSuccess.emit(true) }
                .onFailure { errorMessage = it.message }
            isLoading = false
        }
    }

    fun resetPassword(token: String, newPassword: String) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            resetPasswordUseCase(token, newPassword)
                .onSuccess { _authSuccess.emit(true) }
                .onFailure { errorMessage = it.message }
            isLoading = false
        }
    }

    fun logout() {
        viewModelScope.launch {
            Log.d(tag, "logout called")
            logoutUseCase()
            currentUser = null
        }
    }

    fun clearError() {
        errorMessage = null
    }
}