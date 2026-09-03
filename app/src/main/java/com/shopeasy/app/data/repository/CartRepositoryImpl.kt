package com.shopeasy.app.data.repository

import com.shopeasy.app.data.remote.RetrofitClient
import com.shopeasy.app.domain.model.*
import com.shopeasy.app.domain.repository.CartRepository

class CartRepositoryImpl : CartRepository {

    override suspend fun getCart(): Result<Cart> {
        return try {
            val response = RetrofitClient.apiService.getCart()
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.failure(Exception("Failed to fetch cart"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun addToCart(request: AddToCartRequest): Result<Cart> {
        return try {
            val response = RetrofitClient.apiService.addToCart(request)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.failure(Exception("Failed to add to cart"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateCartItem(id: String, request: UpdateCartRequest): Result<Cart> {
        return try {
            val response = RetrofitClient.apiService.updateCartItem(id, request)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.failure(Exception("Failed to update cart"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun removeFromCart(id: String): Result<Cart> {
        return try {
            val response = RetrofitClient.apiService.removeFromCart(id)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.failure(Exception("Failed to remove from cart"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun clearCart(): Result<String> {
        return try {
            val response = RetrofitClient.apiService.clearCart()
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success("Cart cleared")
            } else {
                Result.failure(Exception("Failed to clear cart"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
