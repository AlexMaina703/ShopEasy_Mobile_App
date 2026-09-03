package com.shopeasy.app.domain.repository

import com.shopeasy.app.domain.model.*

interface CartRepository {
    suspend fun getCart(): Result<Cart>
    suspend fun addToCart(request: AddToCartRequest): Result<Cart>
    suspend fun updateCartItem(id: String, request: UpdateCartRequest): Result<Cart>
    suspend fun removeFromCart(id: String): Result<Cart>
    suspend fun clearCart(): Result<String>
}
