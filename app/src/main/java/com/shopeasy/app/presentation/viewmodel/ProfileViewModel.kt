package com.shopeasy.app.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shopeasy.app.domain.model.*
import com.shopeasy.app.domain.usecase.*
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val getProfileUseCase: GetProfileUseCase,
    private val updateProfileUseCase: UpdateProfileUseCase,
    private val getAddressesUseCase: GetAddressesUseCase,
    private val addAddressUseCase: AddAddressUseCase,
    private val deleteAddressUseCase: DeleteAddressUseCase,
    private val getPaymentMethodsUseCase: GetPaymentMethodsUseCase,
    private val addPaymentMethodUseCase: AddPaymentMethodUseCase,
    private val deletePaymentMethodUseCase: DeletePaymentMethodUseCase
) : ViewModel() {

    var user by mutableStateOf<User?>(null)
        private set
    var addresses by mutableStateOf<List<Address>>(emptyList())
        private set
    var paymentMethods by mutableStateOf<List<PaymentMethod>>(emptyList())
        private set
    var isLoading by mutableStateOf(false)
        private set
    var errorMessage by mutableStateOf<String?>(null)
        private set

    private val _operationSuccess = MutableSharedFlow<String>()
    val operationSuccess = _operationSuccess.asSharedFlow()

    init { loadProfile() }

    fun loadProfile() {
        viewModelScope.launch {
            isLoading = true; errorMessage = null
            getProfileUseCase()
                .onSuccess { user = it }
                .onFailure { errorMessage = it.message }
            isLoading = false
        }
    }

    fun updateProfile(fullName: String? = null, phone: String? = null, avatarUrl: String? = null) {
        viewModelScope.launch {
            isLoading = true
            updateProfileUseCase(fullName, phone, avatarUrl)
                .onSuccess { user = it; _operationSuccess.emit("Profile updated") }
                .onFailure { errorMessage = it.message }
            isLoading = false
        }
    }

    fun loadAddresses() {
        viewModelScope.launch {
            getAddressesUseCase()
                .onSuccess { addresses = it }
                .onFailure { errorMessage = it.message }
        }
    }

    fun addAddress(request: AddAddressRequest) {
        viewModelScope.launch {
            isLoading = true
            addAddressUseCase(request)
                .onSuccess { loadAddresses(); _operationSuccess.emit("Address added") }
                .onFailure { errorMessage = it.message }
            isLoading = false
        }
    }

    fun deleteAddress(id: String) {
        viewModelScope.launch {
            deleteAddressUseCase(id)
                .onSuccess { loadAddresses(); _operationSuccess.emit("Address deleted") }
                .onFailure { errorMessage = it.message }
        }
    }

    fun loadPaymentMethods() {
        viewModelScope.launch {
            getPaymentMethodsUseCase()
                .onSuccess { paymentMethods = it }
                .onFailure { errorMessage = it.message }
        }
    }

    fun addPaymentMethod(request: AddPaymentMethodRequest) {
        viewModelScope.launch {
            isLoading = true
            addPaymentMethodUseCase(request)
                .onSuccess { loadPaymentMethods(); _operationSuccess.emit("Payment method added") }
                .onFailure { errorMessage = it.message }
            isLoading = false
        }
    }

    fun deletePaymentMethod(id: String) {
        viewModelScope.launch {
            deletePaymentMethodUseCase(id)
                .onSuccess { loadPaymentMethods(); _operationSuccess.emit("Payment method deleted") }
                .onFailure { errorMessage = it.message }
        }
    }
}
