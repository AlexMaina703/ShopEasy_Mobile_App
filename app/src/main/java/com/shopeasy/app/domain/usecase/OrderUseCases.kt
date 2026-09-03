package com.shopeasy.app.domain.usecase

import com.shopeasy.app.domain.model.PlaceOrderRequest
import com.shopeasy.app.domain.repository.OrderRepository

class GetOrdersUseCase(private val repository: OrderRepository) {
    suspend operator fun invoke() = repository.getOrders()
}

class PlaceOrderUseCase(private val repository: OrderRepository) {
    suspend operator fun invoke(addressId: String, paymentMethodId: String, shippingMethod: String = "standard") =
        repository.placeOrder(PlaceOrderRequest(addressId, paymentMethodId, shippingMethod))
}

class GetOrderDetailUseCase(private val repository: OrderRepository) {
    suspend operator fun invoke(orderId: String) = repository.getOrderById(orderId)
}

class TrackOrderUseCase(private val repository: OrderRepository) {
    suspend operator fun invoke(orderId: String) = repository.trackOrder(orderId)
}
