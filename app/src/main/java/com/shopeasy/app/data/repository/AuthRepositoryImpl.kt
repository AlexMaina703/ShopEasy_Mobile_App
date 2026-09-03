package com.shopeasy.app.data.repository

import com.shopeasy.app.data.local.DataStoreManager
import com.shopeasy.app.data.remote.RetrofitClient
import com.shopeasy.app.domain.model.*
import com.shopeasy.app.domain.repository.AuthRepository
import kotlinx.coroutines.flow.firstOrNull

class AuthRepositoryImpl(private val dataStore: DataStoreManager) : AuthRepository {

    override suspend fun register(request: RegisterRequest): Result<BaseResponse<Any>> {
        return try {
            val response = RetrofitClient.apiService.register(request)
            if (response.isSuccessful) {
                response.body()?.let { body ->
                    body.token?.let { token ->
                        body.user?.let { user ->
                            dataStore.saveAuthData(token, user.id, user.email, user.fullName)
                            RetrofitClient.setToken(token)
                        }
                    }
                    Result.success(body)
                } ?: Result.failure(Exception("Empty response"))
            } else {
                Result.failure(Exception(response.errorBody()?.string() ?: "Registration failed"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun login(request: LoginRequest): Result<BaseResponse<Any>> {
        return try {
            val response = RetrofitClient.apiService.login(request)
            if (response.isSuccessful) {
                response.body()?.let { body ->
                    body.token?.let { token ->
                        body.user?.let { user ->
                            dataStore.saveAuthData(token, user.id, user.email, user.fullName)
                            RetrofitClient.setToken(token)
                        }
                    }
                    Result.success(body)
                } ?: Result.failure(Exception("Empty response"))
            } else {
                Result.failure(Exception(response.errorBody()?.string() ?: "Login failed"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun socialLogin(request: SocialLoginRequest): Result<BaseResponse<Any>> {
        return try {
            val response = RetrofitClient.apiService.socialLogin(request)
            if (response.isSuccessful) {
                response.body()?.let { body ->
                    body.token?.let { token ->
                        body.user?.let { user ->
                            dataStore.saveAuthData(token, user.id, user.email, user.fullName)
                            RetrofitClient.setToken(token)
                        }
                    }
                    Result.success(body)
                } ?: Result.failure(Exception("Empty response"))
            } else {
                Result.failure(Exception(response.errorBody()?.string() ?: "Social login failed"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun forgotPassword(request: ForgotPasswordRequest): Result<BaseResponse<Any>> {
        return try {
            val response = RetrofitClient.apiService.forgotPassword(request)
            if (response.isSuccessful) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception(response.errorBody()?.string() ?: "Request failed"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun resetPassword(request: ResetPasswordRequest): Result<BaseResponse<Any>> {
        return try {
            val response = RetrofitClient.apiService.resetPassword(request)
            if (response.isSuccessful) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception(response.errorBody()?.string() ?: "Reset failed"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun loadToken() {
        val token = dataStore.token.firstOrNull()
        RetrofitClient.setToken(token)
    }

    override suspend fun logout() {
        dataStore.clearAuthData()
        RetrofitClient.setToken(null)
    }

    override suspend fun isLoggedIn(): Boolean {
        return dataStore.token.firstOrNull() != null
    }
}
