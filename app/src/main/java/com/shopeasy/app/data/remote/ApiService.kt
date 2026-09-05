package com.shopeasy.app.data.remote

import com.shopeasy.app.domain.model.*
import kotlinx.serialization.json.JsonElement
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    // Auth
    @POST("api/auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<BaseResponse<Any>>

    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequest): Response<BaseResponse<Any>>

    @POST("api/auth/social")
    suspend fun socialLogin(@Body request: SocialLoginRequest): Response<BaseResponse<Any>>

    @POST("api/auth/forgot-password")
    suspend fun forgotPassword(@Body request: ForgotPasswordRequest): Response<BaseResponse<Any>>

    @POST("api/auth/reset-password")
    suspend fun resetPassword(@Body request: ResetPasswordRequest): Response<BaseResponse<Any>>

    // User
    @GET("api/user/profile")
    suspend fun getProfile(): Response<BaseResponse<User>>

    @PUT("api/user/profile")
    suspend fun updateProfile(@Body request: UpdateProfileRequest): Response<BaseResponse<User>>

    @GET("api/user/addresses")
    suspend fun getAddresses(): Response<BaseResponse<List<Address>>>

    @POST("api/user/addresses")
    suspend fun addAddress(@Body request: AddAddressRequest): Response<BaseResponse<Address>>

    @DELETE("api/user/addresses/{id}")
    suspend fun deleteAddress(@Path("id") id: String): Response<BaseResponse<Any>>

    @GET("api/user/payment-methods")
    suspend fun getPaymentMethods(): Response<BaseResponse<List<PaymentMethod>>>

    @POST("api/user/payment-methods")
    suspend fun addPaymentMethod(@Body request: AddPaymentMethodRequest): Response<BaseResponse<PaymentMethod>>

    @DELETE("api/user/payment-methods/{id}")
    suspend fun deletePaymentMethod(@Path("id") id: String): Response<BaseResponse<Any>>

    // Products
    @GET("api/products")
    suspend fun getProducts(
        @Query("categoryId") categoryId: String? = null,
        @Query("minPrice") minPrice: Double? = null,
        @Query("maxPrice") maxPrice: Double? = null,
        @Query("brands") brands: String? = null,
        @Query("search") search: String? = null,
        @Query("sortBy") sortBy: String? = null,
        @Query("page") page: Int = 1,
        @Query("pageSize") pageSize: Int = 20
    ): Response<BaseResponse<ProductListResponse>>

    @GET("api/products/featured")
    suspend fun getFeaturedProducts(): Response<BaseResponse<List<Product>>>

    @GET("api/products/{id}")
    suspend fun getProductById(@Path("id") id: String): Response<BaseResponse<Product>>

    @GET("api/products/{id}/related")
    suspend fun getRelatedProducts(@Path("id") id: String): Response<BaseResponse<List<Product>>>

    @GET("api/categories")
    suspend fun getCategories(): Response<BaseResponse<List<Category>>>

    // Cart
    @GET("api/cart")
    suspend fun getCart(): Response<BaseResponse<Cart>>

    @POST("api/cart")
    suspend fun addToCart(@Body request: AddToCartRequest): Response<BaseResponse<Cart>>

    @PUT("api/cart/{id}")
    suspend fun updateCartItem(@Path("id") id: String, @Body request: UpdateCartRequest): Response<BaseResponse<Cart>>

    @DELETE("api/cart/{id}")
    suspend fun removeFromCart(@Path("id") id: String): Response<BaseResponse<Cart>>

    @DELETE("api/cart")
    suspend fun clearCart(): Response<BaseResponse<Any>>

    // Orders
    @GET("api/orders")
    suspend fun getOrders(): Response<BaseResponse<Any>>

    @POST("api/orders")
    suspend fun placeOrder(@Body request: PlaceOrderRequest): Response<BaseResponse<Order>>

    @GET("api/orders/{id}")
    suspend fun getOrderById(@Path("id") id: String): Response<BaseResponse<Order>>

    @GET("api/orders/{id}/track")
    suspend fun trackOrder(@Path("id") id: String): Response<BaseResponse<List<TrackingEvent>>>

    // Wishlist
    @GET("api/wishlist")
    suspend fun getWishlist(): Response<BaseResponse<List<WishlistItem>>>

    @POST("api/wishlist/{productId}")
    suspend fun addToWishlist(@Path("productId") productId: String): Response<BaseResponse<Any>>

    @DELETE("api/wishlist/{id}")
    suspend fun removeFromWishlist(@Path("id") id: String): Response<BaseResponse<Any>>

    // Notifications
    @GET("api/notifications")
    suspend fun getNotifications(): Response<BaseResponse<List<NotificationItem>>>

    @GET("api/notifications/unread-count")
    suspend fun getUnreadCount(): Response<BaseResponse<Map<String, Int>>>

    @PUT("api/notifications/{id}/read")
    suspend fun markNotificationRead(@Path("id") id: String): Response<BaseResponse<Any>>

    @PUT("api/notifications/read-all")
    suspend fun markAllNotificationsRead(): Response<BaseResponse<Any>>

    @DELETE("api/notifications/{id}")
    suspend fun deleteNotification(@Path("id") id: String): Response<BaseResponse<Any>>
}
