package com.shopeasy.app.domain.usecase

import com.shopeasy.app.domain.repository.ProductRepository

class GetProductsUseCase(private val repository: ProductRepository) {
    suspend operator fun invoke(
        categoryId: String? = null,
        minPrice: Double? = null,
        maxPrice: Double? = null,
        brands: String? = null,
        search: String? = null,
        sortBy: String? = null,
        page: Int = 1,
        pageSize: Int = 20
    ) = repository.getProducts(categoryId, minPrice, maxPrice, brands, search, sortBy, page, pageSize)
}

class GetFeaturedProductsUseCase(private val repository: ProductRepository) {
    suspend operator fun invoke() = repository.getFeaturedProducts()
}

class GetProductDetailUseCase(private val repository: ProductRepository) {
    suspend operator fun invoke(id: String) = repository.getProductById(id)
}

class GetRelatedProductsUseCase(private val repository: ProductRepository) {
    suspend operator fun invoke(id: String) = repository.getRelatedProducts(id)
}

class GetCategoriesUseCase(private val repository: ProductRepository) {
    suspend operator fun invoke() = repository.getCategories()
}
