package com.shopeasy.app.domain.usecase

import com.shopeasy.app.domain.model.AddToCartRequest
import com.shopeasy.app.domain.model.UpdateCartRequest
import com.shopeasy.app.domain.repository.CartRepository

class GetCartUseCase(private val repository: CartRepository) {
    suspend operator fun invoke() = repository.getCart()
}

class AddToCartUseCase(private val repository: CartRepository) {
    suspend operator fun invoke(productId: String, quantity: Int, color: String? = null, storage: String? = null) =
        repository.addToCart(AddToCartRequest(productId, quantity, color, storage))
}

class UpdateCartItemUseCase(private val repository: CartRepository) {
    suspend operator fun invoke(itemId: String, quantity: Int) =
        repository.updateCartItem(itemId, UpdateCartRequest(quantity))
}

class RemoveFromCartUseCase(private val repository: CartRepository) {
    suspend operator fun invoke(itemId: String) = repository.removeFromCart(itemId)
}

class ClearCartUseCase(private val repository: CartRepository) {
    suspend operator fun invoke() = repository.clearCart()
}
