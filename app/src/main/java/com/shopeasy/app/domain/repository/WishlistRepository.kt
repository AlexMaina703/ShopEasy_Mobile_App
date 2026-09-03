package com.shopeasy.app.domain.repository

import com.shopeasy.app.domain.model.*

interface WishlistRepository {
    suspend fun getWishlist(): Result<List<WishlistItem>>
    suspend fun addToWishlist(productId: String): Result<String>
    suspend fun removeFromWishlist(id: String): Result<String>
}
