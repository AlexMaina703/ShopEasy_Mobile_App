package com.shopeasy.app.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shopeasy.app.domain.model.Cart
import com.shopeasy.app.domain.usecase.*
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class CartViewModel(
    private val getCartUseCase: GetCartUseCase,
    private val addToCartUseCase: AddToCartUseCase,
    private val updateCartItemUseCase: UpdateCartItemUseCase,
    private val removeFromCartUseCase: RemoveFromCartUseCase,
    private val clearCartUseCase: ClearCartUseCase
) : ViewModel() {

    var cart by mutableStateOf<Cart?>(null)
        private set
    var isLoading by mutableStateOf(false)
        private set
    var errorMessage by mutableStateOf<String?>(null)
        private set

    private val _operationSuccess = MutableSharedFlow<String>()
    val operationSuccess = _operationSuccess.asSharedFlow()

    init { loadCart() }

    fun loadCart() {
        viewModelScope.launch {
            isLoading = true; errorMessage = null
            getCartUseCase()
                .onSuccess { cart = it }
                .onFailure { errorMessage = it.message }
            isLoading = false
        }
    }

    fun addToCart(productId: String, quantity: Int, color: String? = null, storage: String? = null) {
        viewModelScope.launch {
            isLoading = true
            addToCartUseCase(productId, quantity, color, storage)
                .onSuccess { cart = it; _operationSuccess.emit("Added to cart") }
                .onFailure { errorMessage = it.message }
            isLoading = false
        }
    }

    fun updateQuantity(itemId: String, quantity: Int) {
        viewModelScope.launch {
            updateCartItemUseCase(itemId, quantity)
                .onSuccess { cart = it }
                .onFailure { errorMessage = it.message }
        }
    }

    fun removeFromCart(itemId: String) {
        viewModelScope.launch {
            removeFromCartUseCase(itemId)
                .onSuccess { cart = it }
                .onFailure { errorMessage = it.message }
        }
    }

    fun clearCart() {
        viewModelScope.launch {
            clearCartUseCase()
                .onSuccess { cart = Cart(emptyList(), 0.0, 0.0, 0.0, 0); _operationSuccess.emit("Cart cleared") }
                .onFailure { errorMessage = it.message }
        }
    }
}
