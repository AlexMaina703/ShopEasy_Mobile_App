package com.shopeasy.app.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shopeasy.app.domain.model.WishlistItem
import com.shopeasy.app.domain.usecase.AddToWishlistUseCase
import com.shopeasy.app.domain.usecase.GetWishlistUseCase
import com.shopeasy.app.domain.usecase.RemoveFromWishlistUseCase
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class WishlistViewModel(
    private val getWishlistUseCase: GetWishlistUseCase,
    private val addToWishlistUseCase: AddToWishlistUseCase,
    private val removeFromWishlistUseCase: RemoveFromWishlistUseCase
) : ViewModel() {

    var wishlist by mutableStateOf<List<WishlistItem>>(emptyList())
        private set
    var isLoading by mutableStateOf(false)
        private set
    var errorMessage by mutableStateOf<String?>(null)
        private set

    private val _operationSuccess = MutableSharedFlow<String>()
    val operationSuccess = _operationSuccess.asSharedFlow()

    init { loadWishlist() }

    fun loadWishlist() {
        viewModelScope.launch {
            isLoading = true; errorMessage = null
            getWishlistUseCase()
                .onSuccess { wishlist = it }
                .onFailure { errorMessage = it.message }
            isLoading = false
        }
    }

    fun addToWishlist(productId: String) {
        viewModelScope.launch {
            addToWishlistUseCase(productId)
                .onSuccess { loadWishlist(); _operationSuccess.emit("Added to wishlist") }
                .onFailure { errorMessage = it.message }
        }
    }

    fun removeFromWishlist(id: String) {
        viewModelScope.launch {
            removeFromWishlistUseCase(id)
                .onSuccess { loadWishlist(); _operationSuccess.emit("Removed from wishlist") }
                .onFailure { errorMessage = it.message }
        }
    }
}
