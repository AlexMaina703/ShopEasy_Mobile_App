package com.shopeasy.app.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shopeasy.app.domain.model.Category
import com.shopeasy.app.domain.model.Product
import com.shopeasy.app.domain.usecase.GetCategoriesUseCase
import com.shopeasy.app.domain.usecase.GetProductDetailUseCase
import com.shopeasy.app.domain.usecase.GetProductsUseCase
import com.shopeasy.app.domain.usecase.GetRelatedProductsUseCase
import kotlinx.coroutines.launch

class ProductViewModel(
    private val getProductsUseCase: GetProductsUseCase,
    private val getProductDetailUseCase: GetProductDetailUseCase,
    private val getRelatedProductsUseCase: GetRelatedProductsUseCase,
    private val getCategoriesUseCase: GetCategoriesUseCase
) : ViewModel() {

    // UI State
    var products by mutableStateOf<List<Product>>(emptyList())
        private set

    var currentProduct by mutableStateOf<Product?>(null)
        private set

    var relatedProducts by mutableStateOf<List<Product>>(emptyList())
        private set

    var categories by mutableStateOf<List<Category>>(emptyList())
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    var totalPages by mutableStateOf(1)
        private set

    var currentPage by mutableStateOf(1)
        private set

    fun loadProducts(
        categoryId: String? = null,
        minPrice: Double? = null,
        maxPrice: Double? = null,
        brands: String? = null,
        search: String? = null,
        sortBy: String? = null,
        page: Int = 1,
        pageSize: Int = 20
    ) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null

            getProductsUseCase(categoryId, minPrice, maxPrice, brands, search, sortBy, page, pageSize)
                .onSuccess { result ->
                    products = result.products
                    totalPages = result.totalPages
                    currentPage = result.page
                }
                .onFailure { error ->
                    errorMessage = error.message
                }

            isLoading = false
        }
    }

    fun loadProductDetail(productId: String) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null

            getProductDetailUseCase(productId)
                .onSuccess { product ->
                    currentProduct = product
                }
                .onFailure { error ->
                    errorMessage = error.message
                }

            isLoading = false
        }
    }

    fun loadRelatedProducts(productId: String) {
        viewModelScope.launch {
            getRelatedProductsUseCase(productId)
                .onSuccess { products ->
                    relatedProducts = products
                }
        }
    }

    fun loadCategories() {
        viewModelScope.launch {
            getCategoriesUseCase()
                .onSuccess { categoryList ->
                    categories = categoryList
                }
        }
    }
}