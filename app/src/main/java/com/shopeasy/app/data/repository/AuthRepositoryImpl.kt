package com.shopeasy.app.data.repository

import android.util.Log
import com.google.gson.Gson
import com.google.gson.JsonObject
import com.shopeasy.app.data.local.DataStoreManager
import com.shopeasy.app.data.remote.RetrofitClient
import com.shopeasy.app.data.remote.UnauthorizedException
import com.shopeasy.app.domain.model.*
import com.shopeasy.app.domain.repository.AuthRepository

class AuthRepositoryImpl(private val dataStore: DataStoreManager) : AuthRepository {

    private val gson = Gson()
    private val tag = "AuthRepository"

    /**
     * Extracts a [Pair] of (token, user) from the [BaseResponse].
     * Tries two strategies:
     * 1. Directly from the root of the response (if BaseResponse has token/user fields).
     * 2. From the nested 'data' object.
     * Logs the full response JSON for debugging.
     */
    private fun extractAuthData(response: BaseResponse<Any>): Pair<String, User>? {
        // Log the full response to see its exact structure
        val fullJson = gson.toJson(response)
        Log.d(tag, "extractAuthData: full response = $fullJson")

        // Convert the whole response to a JsonObject for flexible navigation
        val root = try {
            gson.toJsonTree(response).asJsonObject
        } catch (e: Exception) {
            Log.e(tag, "extractAuthData: failed to convert response to JsonObject", e)
            return null
        }

        // Strategy 1: Try to get token and user from the root of BaseResponse
        val tokenFromRoot = root.get("token")?.asString
        val userFromRoot = root.get("user")?.asJsonObject

        if (!tokenFromRoot.isNullOrEmpty() && userFromRoot != null) {
            val user = parseUserFromJson(userFromRoot)
            Log.d(tag, "extractAuthData: extracted from root, token=${tokenFromRoot.take(6)}...")
            return tokenFromRoot to user
        }

        // Strategy 2: Fallback to the 'data' field
        val dataObj = root.get("data")?.asJsonObject
        if (dataObj == null) {
            Log.e(tag, "extractAuthData: no 'data' field and root extraction failed")
            return null
        }

        val token = dataObj.get("token")?.asString
        if (token.isNullOrEmpty()) {
            Log.e(tag, "extractAuthData: token missing in data field")
            return null
        }

        val userJson = dataObj.get("user")?.asJsonObject
        if (userJson == null) {
            Log.e(tag, "extractAuthData: user missing in data field")
            return null
        }

        val user = parseUserFromJson(userJson)
        Log.d(tag, "extractAuthData: extracted from data field, token=${token.take(6)}...")
        return token to user
    }

    /**
     * Parses a [User] from a [JsonObject] using the expected field names.
     */
    private fun parseUserFromJson(json: JsonObject): User {
        return User(
            id = json.get("id")?.asString ?: "",
            fullName = json.get("fullName")?.asString ?: "",
            email = json.get("email")?.asString ?: "",
            avatarUrl = json.get("avatarUrl")?.asString,
            phone = json.get("phone")?.asString,
            provider = json.get("provider")?.asString ?: "",
            emailVerified = json.get("emailVerified")?.asBoolean ?: false,
            createdAt = json.get("createdAt")?.asString ?: ""
        )
    }

    // ---------- VALIDATE TOKEN ----------
    override suspend fun validateToken(): Result<User> {
        Log.d(tag, "validateToken: called")
        return try {
            val localToken = dataStore.getToken()
            if (localToken.isNullOrEmpty()) {
                Log.e(tag, "validateToken: local token is null or empty")
                return Result.failure(Exception("No token saved"))
            }

            Log.d(tag, "validateToken: making API call with token: ${localToken.take(6)}...")
            val response = RetrofitClient.apiService.getProfile()

            Log.d(tag, "validateToken: response code = ${response.code()}")
            Log.d(tag, "validateToken: response body = ${response.body()}")
            response.errorBody()?.string()?.let { error ->
                Log.d(tag, "validateToken: error body = $error")
            }

            if (response.isSuccessful) {
                val user = response.body()?.data
                if (user != null) {
                    dataStore.updateUserProfile(user.email, user.fullName)
                    Log.d(tag, "validateToken: user validated: ${user.email}")
                    Result.success(user)
                } else {
                    Log.e(tag, "validateToken: user data missing in successful response")
                    Result.failure(Exception("User data missing in response"))
                }
            } else {
                val errorMsg = "Validation failed with code ${response.code()}"
                Log.e(tag, errorMsg)
                Result.failure(Exception(errorMsg))
            }
        } catch (e: UnauthorizedException) {
            Log.e(tag, "validateToken: UnauthorizedException – token invalid/expired")
            dataStore.clearAuthData()
            RetrofitClient.setToken(null)
            Result.failure(e)
        } catch (e: Exception) {
            Log.e(tag, "validateToken: unexpected error", e)
            Result.failure(e)
        }
    }

    // ---------- AUTH OPERATIONS ----------
    override suspend fun register(request: RegisterRequest): Result<BaseResponse<Any>> {
        return try {
            val response = RetrofitClient.apiService.register(request)
            if (response.isSuccessful) {
                response.body()?.let { body ->
                    val authData = extractAuthData(body)
                    if (authData != null) {
                        val (token, user) = authData
                        dataStore.saveAuthData(token, user.id, user.email, user.fullName)
                        RetrofitClient.setToken(token)
                        Log.d(tag, "register: token saved (${token.take(6)}...)")
                    } else {
                        Log.e(tag, "register: failed to extract auth data")
                    }
                    Result.success(body)
                } ?: Result.failure(Exception("Empty response"))
            } else {
                val error = response.errorBody()?.string() ?: "Registration failed"
                Log.e(tag, "register failed: ${response.code()} - $error")
                Result.failure(Exception(error))
            }
        } catch (e: Exception) {
            Log.e(tag, "register exception", e)
            Result.failure(e)
        }
    }

    override suspend fun login(request: LoginRequest): Result<BaseResponse<Any>> {
        return try {
            val response = RetrofitClient.apiService.login(request)
            if (response.isSuccessful) {
                response.body()?.let { body ->
                    val authData = extractAuthData(body)
                    if (authData != null) {
                        val (token, user) = authData
                        dataStore.saveAuthData(token, user.id, user.email, user.fullName)
                        RetrofitClient.setToken(token)
                        Log.d(tag, "login: token saved (${token.take(6)}...)")
                    } else {
                        Log.e(tag, "login: failed to extract auth data")
                    }
                    Result.success(body)
                } ?: Result.failure(Exception("Empty response"))
            } else {
                val error = response.errorBody()?.string() ?: "Login failed"
                Log.e(tag, "login failed: ${response.code()} - $error")
                Result.failure(Exception(error))
            }
        } catch (e: Exception) {
            Log.e(tag, "login exception", e)
            Result.failure(e)
        }
    }

    override suspend fun socialLogin(request: SocialLoginRequest): Result<BaseResponse<Any>> {
        return try {
            val response = RetrofitClient.apiService.socialLogin(request)
            if (response.isSuccessful) {
                response.body()?.let { body ->
                    val authData = extractAuthData(body)
                    if (authData != null) {
                        val (token, user) = authData
                        dataStore.saveAuthData(token, user.id, user.email, user.fullName)
                        RetrofitClient.setToken(token)
                        Log.d(tag, "socialLogin: token saved (${token.take(6)}...)")
                    } else {
                        Log.e(tag, "socialLogin: failed to extract auth data")
                    }
                    Result.success(body)
                } ?: Result.failure(Exception("Empty response"))
            } else {
                val error = response.errorBody()?.string() ?: "Social login failed"
                Log.e(tag, "socialLogin failed: ${response.code()} - $error")
                Result.failure(Exception(error))
            }
        } catch (e: Exception) {
            Log.e(tag, "socialLogin exception", e)
            Result.failure(e)
        }
    }

    override suspend fun forgotPassword(request: ForgotPasswordRequest): Result<BaseResponse<Any>> {
        return try {
            val response = RetrofitClient.apiService.forgotPassword(request)
            if (response.isSuccessful) {
                Result.success(response.body()!!)
            } else {
                val error = response.errorBody()?.string() ?: "Request failed"
                Log.e(tag, "forgotPassword failed: ${response.code()} - $error")
                Result.failure(Exception(error))
            }
        } catch (e: Exception) {
            Log.e(tag, "forgotPassword exception", e)
            Result.failure(e)
        }
    }

    override suspend fun resetPassword(request: ResetPasswordRequest): Result<BaseResponse<Any>> {
        return try {
            val response = RetrofitClient.apiService.resetPassword(request)
            if (response.isSuccessful) {
                Result.success(response.body()!!)
            } else {
                val error = response.errorBody()?.string() ?: "Reset failed"
                Log.e(tag, "resetPassword failed: ${response.code()} - $error")
                Result.failure(Exception(error))
            }
        } catch (e: Exception) {
            Log.e(tag, "resetPassword exception", e)
            Result.failure(e)
        }
    }

    override suspend fun loadToken() {
        val token = dataStore.getToken()
        Log.d(tag, "loadToken: token = ${token?.take(6)}")
        RetrofitClient.setToken(token)
    }

    override suspend fun logout() {
        dataStore.clearAuthData()
        RetrofitClient.setToken(null)
        Log.d(tag, "logout: cleared")
    }

    override suspend fun isLoggedIn(): Boolean {
        val token = dataStore.getToken()
        Log.d(tag, "isLoggedIn: ${token != null}")
        return token != null
    }
}