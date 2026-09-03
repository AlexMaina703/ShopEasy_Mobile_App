package com.shopeasy.app.domain.usecase

import com.shopeasy.app.domain.model.*
import com.shopeasy.app.domain.repository.UserRepository

class GetProfileUseCase(private val repository: UserRepository) {
    suspend operator fun invoke() = repository.getProfile()
}

class UpdateProfileUseCase(private val repository: UserRepository) {
    suspend operator fun invoke(fullName: String? = null, phone: String? = null, avatarUrl: String? = null) =
        repository.updateProfile(UpdateProfileRequest(fullName, phone, avatarUrl))
}

class GetAddressesUseCase(private val repository: UserRepository) {
    suspend operator fun invoke() = repository.getAddresses()
}

class AddAddressUseCase(private val repository: UserRepository) {
    suspend operator fun invoke(request: AddAddressRequest) = repository.addAddress(request)
}

class DeleteAddressUseCase(private val repository: UserRepository) {
    suspend operator fun invoke(id: String) = repository.deleteAddress(id)
}

class GetPaymentMethodsUseCase(private val repository: UserRepository) {
    suspend operator fun invoke() = repository.getPaymentMethods()
}

class AddPaymentMethodUseCase(private val repository: UserRepository) {
    suspend operator fun invoke(request: AddPaymentMethodRequest) = repository.addPaymentMethod(request)
}

class DeletePaymentMethodUseCase(private val repository: UserRepository) {
    suspend operator fun invoke(id: String) = repository.deletePaymentMethod(id)
}
