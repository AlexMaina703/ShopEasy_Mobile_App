package com.shopeasy.app.domain.repository

import com.shopeasy.app.domain.model.*

interface OrderRepository {
    suspend fun getOrders(): Result<List<Order>>
    suspend fun placeOrder(request: PlaceOrderRequest): Result<Order>
    suspend fun getOrderById(id: String): Result<Order>
    suspend fun trackOrder(id: String): Result<List<TrackingEvent>>
}
