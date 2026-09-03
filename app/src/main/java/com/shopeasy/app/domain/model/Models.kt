package com.shopeasy.app.domain.model

import com.google.gson.annotations.SerializedName

data class BaseResponse<T>(
    @SerializedName("success") val success: Boolean,
    @SerializedName("message") val message: String,
    @SerializedName("data") val data: T? = null,
    @SerializedName("token") val token: String? = null,
    @SerializedName("user") val user: User? = null
)

data class User(
    @SerializedName("id") val id: String,
    @SerializedName("email") val email: String,
    @SerializedName("fullName") val fullName: String,
    @SerializedName("phone") val phone: String?,
    @SerializedName("avatarUrl") val avatarUrl: String?,
    @SerializedName("provider") val provider: String,
    @SerializedName("emailVerified") val emailVerified: Boolean,
    @SerializedName("createdAt") val createdAt: String
)

data class Address(
    @SerializedName("id") val id: String,
    @SerializedName("label") val label: String,
    @SerializedName("fullName") val fullName: String,
    @SerializedName("phone") val phone: String,
    @SerializedName("address") val address: String,
    @SerializedName("city") val city: String,
    @SerializedName("postalCode") val postalCode: String,
    @SerializedName("isDefault") val isDefault: Boolean
)

data class PaymentMethod(
    @SerializedName("id")
    val id: String,

    @SerializedName("cardType")
    val cardType: String,

    @SerializedName("lastFour")
    val lastFour: String,

    @SerializedName("provider")
    val provider: String,

    @SerializedName("expiryMonth")
    val expiryMonth: Int,

    @SerializedName("expiryYear")
    val expiryYear: Int,

    @SerializedName("isDefault")
    val isDefault: Boolean
)

data class Category(
    @SerializedName("id") val id: String,
    @SerializedName("name") val name: String,
    @SerializedName("description") val description: String?,
    @SerializedName("image") val image: String?
)

data class Product(
    @SerializedName("id") val id: String,
    @SerializedName("name") val name: String,
    @SerializedName("description") val description: String?,
    @SerializedName("price") val price: Double,
    @SerializedName("originalPrice") val originalPrice: Double?,
    @SerializedName("categoryId") val categoryId: String,
    @SerializedName("brand") val brand: String,
    @SerializedName("images") val images: List<String>,
    @SerializedName("colors") val colors: List<String>?,
    @SerializedName("storageOptions") val storageOptions: List<String>?,
    @SerializedName("rating") val rating: Double?,
    @SerializedName("reviewCount") val reviewCount: Int?,
    @SerializedName("stock") val stock: Int,
    @SerializedName("specs") val specs: Map<String, String>?,
    @SerializedName("featured") val featured: Boolean = false,
    @SerializedName("discount") val discount: Int? = null,
    @SerializedName("discountPercent") val discountPercent: Int? = null
)

data class ProductListResponse(
    @SerializedName("products") val products: List<Product>,
    @SerializedName("total") val total: Int,
    @SerializedName("page") val page: Int,
    @SerializedName("pageSize") val pageSize: Int,
    @SerializedName("totalPages") val totalPages: Int
)

data class CartItem(
    @SerializedName("id") val id: String,
    @SerializedName("product") val product: Product,
    @SerializedName("quantity") val quantity: Int,
    @SerializedName("selectedColor") val selectedColor: String?,
    @SerializedName("selectedStorage") val selectedStorage: String?
)

data class Cart(
    @SerializedName("items") val items: List<CartItem>,
    @SerializedName("subtotal") val subtotal: Double,
    @SerializedName("shipping") val shipping: Double,
    @SerializedName("total") val total: Double,
    @SerializedName("itemCount") val itemCount: Int
)

data class OrderItem(
    @SerializedName("id") val id: String,
    @SerializedName("productId") val productId: String,
    @SerializedName("productName") val productName: String,
    @SerializedName("productImage") val productImage: String?,
    @SerializedName("quantity") val quantity: Int,
    @SerializedName("price") val price: Double,
    @SerializedName("color") val color: String?,
    @SerializedName("storage") val storage: String?
)

data class Order(
    @SerializedName("id") val id: String,
    @SerializedName("orderNumber") val orderNumber: String,
    @SerializedName("status") val status: String,
    @SerializedName("items") val items: List<OrderItem>,
    @SerializedName("subtotal") val subtotal: Double,
    @SerializedName("shipping") val shipping: Double,
    @SerializedName("total") val total: Double,
    @SerializedName("shippingAddress") val shippingAddress: Address?,
    @SerializedName("paymentMethod") val paymentMethod: PaymentMethod?,
    @SerializedName("tracking") val tracking: List<TrackingEvent>?,
    @SerializedName("createdAt") val createdAt: String,
    @SerializedName("updatedAt") val updatedAt: String
)

data class TrackingEvent(
    @SerializedName("id") val id: String,
    @SerializedName("status") val status: String,
    @SerializedName("location") val location: String?,
    @SerializedName("note") val note: String?,
    @SerializedName("timestamp") val timestamp: String
)

data class WishlistItem(
    @SerializedName("id") val id: String,
    @SerializedName("product") val product: Product,
    @SerializedName("addedAt") val addedAt: String
)

data class NotificationItem(
    @SerializedName("id") val id: String,
    @SerializedName("type") val type: String,
    @SerializedName("title") val title: String,
    @SerializedName("message") val message: String,
    @SerializedName("read") val read: Boolean,
    @SerializedName("createdAt") val createdAt: String
)
