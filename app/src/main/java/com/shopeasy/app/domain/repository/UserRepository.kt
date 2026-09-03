package com.shopeasy.app.domain.repository

import com.shopeasy.app.domain.model.*

interface UserRepository {
    suspend fun getProfile(): Result<User>
    suspend fun updateProfile(request: UpdateProfileRequest): Result<User>
    suspend fun getAddresses(): Result<List<Address>>
    suspend fun addAddress(request: AddAddressRequest): Result<Address>
    suspend fun deleteAddress(id: String): Result<String>
    suspend fun getPaymentMethods(): Result<List<PaymentMethod>>
    suspend fun addPaymentMethod(request: AddPaymentMethodRequest): Result<PaymentMethod>
    suspend fun deletePaymentMethod(id: String): Result<String>
}
