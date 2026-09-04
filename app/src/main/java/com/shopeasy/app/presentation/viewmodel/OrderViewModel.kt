package com.shopeasy.app.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shopeasy.app.domain.model.Order
import com.shopeasy.app.domain.model.TrackingEvent
import com.shopeasy.app.domain.usecase.*
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class OrderViewModel(
    private val getOrdersUseCase: GetOrdersUseCase,
    private val placeOrderUseCase: PlaceOrderUseCase,
    private val getOrderDetailUseCase: GetOrderDetailUseCase,
    private val trackOrderUseCase: TrackOrderUseCase
) : ViewModel() {

    var orders by mutableStateOf<List<Order>>(emptyList())
        private set
    var currentOrder by mutableStateOf<Order?>(null)
        private set
    var trackingEvents by mutableStateOf<List<TrackingEvent>>(emptyList())
        private set
    var isLoading by mutableStateOf(false)
        private set
    var errorMessage by mutableStateOf<String?>(null)
        private set

    private val _orderPlaced = MutableSharedFlow<Order>()
    val orderPlaced = _orderPlaced.asSharedFlow()

    init { loadOrders() }

    fun loadOrders() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            getOrdersUseCase()
                .onSuccess { orders = it }
                .onFailure { errorMessage = it.message }
            isLoading = false
        }
    }

    fun placeOrder(addressId: String, paymentMethodId: String, shippingMethod: String = "standard") {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            placeOrderUseCase(addressId, paymentMethodId, shippingMethod)
                .onSuccess {
                    currentOrder = it
                    _orderPlaced.emit(it)
                }
                .onFailure { errorMessage = it.message }
            isLoading = false
        }
    }

    fun getOrderDetail(orderId: String) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            getOrderDetailUseCase(orderId)
                .onSuccess { currentOrder = it }
                .onFailure { errorMessage = it.message }
            isLoading = false
        }
    }

    fun trackOrder(orderId: String) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            trackOrderUseCase(orderId)
                .onSuccess { trackingEvents = it }
                .onFailure { errorMessage = it.message }
            isLoading = false
        }
    }
}