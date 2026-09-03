package com.shopeasy.app.data.repository

import com.shopeasy.app.data.remote.RetrofitClient
import com.shopeasy.app.domain.model.*
import com.shopeasy.app.domain.repository.WishlistRepository

class WishlistRepositoryImpl : WishlistRepository {

    override suspend fun getWishlist(): Result<List<WishlistItem>> {
        return try {
            val response = RetrofitClient.apiService.getWishlist()
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()!!.data ?: emptyList())
            } else {
                Result.failure(Exception("Failed to fetch wishlist"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun addToWishlist(productId: String): Result<String> {
        return try {
            val response = RetrofitClient.apiService.addToWishlist(productId)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success("Added")
            } else {
                Result.failure(Exception("Failed to add to wishlist"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun removeFromWishlist(id: String): Result<String> {
        return try {
            val response = RetrofitClient.apiService.removeFromWishlist(id)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success("Removed")
            } else {
                Result.failure(Exception("Failed to remove from wishlist"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
