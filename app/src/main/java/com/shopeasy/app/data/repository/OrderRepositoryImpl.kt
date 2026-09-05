package com.shopeasy.app.data.repository

import android.util.Log
import com.google.gson.Gson
import com.shopeasy.app.data.remote.RetrofitClient
import com.shopeasy.app.domain.model.*
import com.shopeasy.app.domain.repository.OrderRepository

class OrderRepositoryImpl : OrderRepository {

    private val gson = Gson()

    override suspend fun getOrders(): Result<List<Order>> {
        return try {
            val response = RetrofitClient.apiService.getOrders()
            Log.d("OrderRepo", "Response code: ${response.code()}")
            Log.d("OrderRepo", "Raw response: ${response.body()}")

            if (response.isSuccessful && response.body()?.success == true) {
                val data = response.body()?.data
                val orders = when {
                    data == null -> emptyList()
                    data is List<*> -> {
                        // Each element is a Map; convert to Order
                        data.mapNotNull { item ->
                            try {
                                gson.fromJson(gson.toJson(item), Order::class.java)
                            } catch (e: Exception) {
                                Log.e("OrderRepo", "Failed to convert item: $item", e)
                                null
                            }
                        }
                    }
                    data is Map<*, *> -> {
                        // Fallback: try to find an array under "orders" / "items"
                        val foundList = listOf("orders", "items", "results")
                            .mapNotNull { data[it] as? List<*> }
                            .firstOrNull()
                        foundList?.mapNotNull { item ->
                            try {
                                gson.fromJson(gson.toJson(item), Order::class.java)
                            } catch (e: Exception) {
                                null
                            }
                        } ?: emptyList()
                    }
                    else -> emptyList()
                }
                Log.d("OrderRepo", "Parsed ${orders.size} orders")
                Result.success(orders)
            } else {
                val errorBody = response.errorBody()?.string()
                Log.e("OrderRepo", "API error: $errorBody")
                Result.failure(Exception("Failed to fetch orders: $errorBody"))
            }
        } catch (e: Exception) {
            Log.e("OrderRepo", "Exception: ${e.message}", e)
            Result.failure(e)
        }
    }

    override suspend fun placeOrder(request: PlaceOrderRequest): Result<Order> {
        return try {
            val response = RetrofitClient.apiService.placeOrder(request)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()!!.data!!)
            } else {
                val errorBody = response.errorBody()?.string()
                Result.failure(Exception("Failed to place order: $errorBody"))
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
                val errorBody = response.errorBody()?.string()
                Result.failure(Exception("Failed to fetch order: $errorBody"))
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
                val errorBody = response.errorBody()?.string()
                Result.failure(Exception("Failed to fetch tracking: $errorBody"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}