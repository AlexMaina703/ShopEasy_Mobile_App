package com.shopeasy.app.data.repository

import com.shopeasy.app.data.remote.RetrofitClient
import com.shopeasy.app.domain.model.*
import com.shopeasy.app.domain.repository.ProductRepository

class ProductRepositoryImpl : ProductRepository {

    override suspend fun getProducts(
        categoryId: String?, minPrice: Double?, maxPrice: Double?, brands: String?,
        search: String?, sortBy: String?, page: Int, pageSize: Int
    ): Result<ProductListResponse> {
        return try {
            val response = RetrofitClient.apiService.getProducts(categoryId, minPrice, maxPrice, brands, search, sortBy, page, pageSize)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.failure(Exception("Failed to fetch products"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getFeaturedProducts(): Result<List<Product>> {
        return try {
            val response = RetrofitClient.apiService.getFeaturedProducts()
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()!!.data ?: emptyList())
            } else {
                Result.failure(Exception("Failed to fetch featured products"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getProductById(id: String): Result<Product> {
        return try {
            val response = RetrofitClient.apiService.getProductById(id)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.failure(Exception("Failed to fetch product"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getRelatedProducts(id: String): Result<List<Product>> {
        return try {
            val response = RetrofitClient.apiService.getRelatedProducts(id)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()!!.data ?: emptyList())
            } else {
                Result.failure(Exception("Failed to fetch related products"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getCategories(): Result<List<Category>> {
        return try {
            val response = RetrofitClient.apiService.getCategories()
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()!!.data ?: emptyList())
            } else {
                Result.failure(Exception("Failed to fetch categories"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
