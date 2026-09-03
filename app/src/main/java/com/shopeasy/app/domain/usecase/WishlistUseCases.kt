package com.shopeasy.app.domain.usecase

import com.shopeasy.app.domain.repository.WishlistRepository

class GetWishlistUseCase(private val repository: WishlistRepository) {
    suspend operator fun invoke() = repository.getWishlist()
}

class AddToWishlistUseCase(private val repository: WishlistRepository) {
    suspend operator fun invoke(productId: String) = repository.addToWishlist(productId)
}

class RemoveFromWishlistUseCase(private val repository: WishlistRepository) {
    suspend operator fun invoke(id: String) = repository.removeFromWishlist(id)
}
