package com.shopeasy.app.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shopeasy.app.data.local.DataStoreManager
import com.shopeasy.app.domain.model.Category
import com.shopeasy.app.domain.model.Product
import com.shopeasy.app.domain.usecase.GetCategoriesUseCase
import com.shopeasy.app.domain.usecase.GetFeaturedProductsUseCase
import kotlinx.coroutines.launch

class HomeViewModel(
    private val getCategoriesUseCase: GetCategoriesUseCase,
    private val getFeaturedProductsUseCase: GetFeaturedProductsUseCase,
    private val dataStore: DataStoreManager          // ✅ Added
) : ViewModel() {

    var categories by mutableStateOf<List<Category>>(emptyList())
        private set
    var featuredProducts by mutableStateOf<List<Product>>(emptyList())
        private set
    var isLoading by mutableStateOf(false)
        private set
    var errorMessage by mutableStateOf<String?>(null)
        private set

    // ✅ Greeting based on stored username
    var userName by mutableStateOf("Guest")
        private set

    init {
        loadData()
        loadUserName()   // Load one‑time
    }

    private fun loadUserName() {
        viewModelScope.launch {
            userName = dataStore.getUserName() ?: "Guest"
        }
    }

    fun loadData() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            // Load categories and featured products in parallel
            val categoriesResult = getCategoriesUseCase()
            val featuredResult = getFeaturedProductsUseCase()

            categoriesResult
                .onSuccess { categories = it }
                .onFailure { errorMessage = it.message }
            featuredResult
                .onSuccess { featuredProducts = it }
                .onFailure { errorMessage = it.message }
            isLoading = false
        }
    }
}