package com.shopeasy.app.data.repository

import com.shopeasy.app.data.remote.RetrofitClient
import com.shopeasy.app.domain.model.*
import com.shopeasy.app.domain.repository.UserRepository

class UserRepositoryImpl : UserRepository {

    override suspend fun getProfile(): Result<User> {
        return try {
            val response = RetrofitClient.apiService.getProfile()
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.failure(Exception(response.body()?.message ?: "Failed to fetch profile"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateProfile(request: UpdateProfileRequest): Result<User> {
        return try {
            val response = RetrofitClient.apiService.updateProfile(request)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.failure(Exception(response.body()?.message ?: "Failed to update profile"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getAddresses(): Result<List<Address>> {
        return try {
            val response = RetrofitClient.apiService.getAddresses()
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()!!.data ?: emptyList())
            } else {
                Result.failure(Exception("Failed to fetch addresses"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun addAddress(request: AddAddressRequest): Result<Address> {
        return try {
            val response = RetrofitClient.apiService.addAddress(request)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.failure(Exception("Failed to add address"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteAddress(id: String): Result<String> {
        return try {
            val response = RetrofitClient.apiService.deleteAddress(id)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success("Deleted")
            } else {
                Result.failure(Exception("Failed to delete address"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getPaymentMethods(): Result<List<PaymentMethod>> {
        return try {
            val response = RetrofitClient.apiService.getPaymentMethods()
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()!!.data ?: emptyList())
            } else {
                Result.failure(Exception("Failed to fetch payment methods"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun addPaymentMethod(request: AddPaymentMethodRequest): Result<PaymentMethod> {
        return try {
            val response = RetrofitClient.apiService.addPaymentMethod(request)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.failure(Exception("Failed to add payment method"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deletePaymentMethod(id: String): Result<String> {
        return try {
            val response = RetrofitClient.apiService.deletePaymentMethod(id)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success("Deleted")
            } else {
                Result.failure(Exception("Failed to delete payment method"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
