package com.shopeasy.app.domain.repository

import com.shopeasy.app.domain.model.*

interface ProductRepository {
    suspend fun getProducts(
        categoryId: String? = null,
        minPrice: Double? = null,
        maxPrice: Double? = null,
        brands: String? = null,
        search: String? = null,
        sortBy: String? = null,
        page: Int = 1,
        pageSize: Int = 20
    ): Result<ProductListResponse>
    suspend fun getFeaturedProducts(): Result<List<Product>>
    suspend fun getProductById(id: String): Result<Product>
    suspend fun getRelatedProducts(id: String): Result<List<Product>>
    suspend fun getCategories(): Result<List<Category>>
}
