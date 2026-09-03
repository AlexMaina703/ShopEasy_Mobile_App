package com.shopeasy.app.data.repository

import com.shopeasy.app.data.remote.RetrofitClient
import com.shopeasy.app.domain.model.*
import com.shopeasy.app.domain.repository.OrderRepository

class OrderRepositoryImpl : OrderRepository {

    override suspend fun getOrders(): Result<List<Order>> {
        return try {
            val response = RetrofitClient.apiService.getOrders()
            if (response.isSuccessful && response.body()?.success == true) {
                @Suppress("UNCHECKED_CAST")
                val orders = response.body()!!.data?.get("orders") as? List<Order> ?: emptyList()
                Result.success(orders)
            } else {
                Result.failure(Exception("Failed to fetch orders"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun placeOrder(request: PlaceOrderRequest): Result<Order> {
        return try {
            val response = RetrofitClient.apiService.placeOrder(request)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.failure(Exception("Failed to place order"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getOrderById(id: String): Result<Order> {
        return try {
            val response = RetrofitClient.apiService.getOrderById(id)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.failure(Exception("Failed to fetch order"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun trackOrder(id: String): Result<List<TrackingEvent>> {
        return try {
            val response = RetrofitClient.apiService.trackOrder(id)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()!!.data ?: emptyList())
            } else {
                Result.failure(Exception("Failed to fetch tracking"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
