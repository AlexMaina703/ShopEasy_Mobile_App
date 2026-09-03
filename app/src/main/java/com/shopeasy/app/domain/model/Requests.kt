package com.shopeasy.app.domain.model

data class RegisterRequest(
    val fullName: String,
    val email: String,
    val password: String,
    val phone: String
)

data class LoginRequest(
    val email: String,
    val password: String
)

data class SocialLoginRequest(
    val provider: String,
    val token: String,
    val email: String,
    val fullName: String,
    val providerId: String
)

data class ForgotPasswordRequest(
    val email: String
)

data class ResetPasswordRequest(
    val token: String,
    val newPassword: String
)

data class UpdateProfileRequest(
    val fullName: String? = null,
    val phone: String? = null,
    val avatarUrl: String? = null
)

data class AddAddressRequest(
    val label: String,
    val fullName: String,
    val phone: String,
    val address: String,
    val city: String,
    val postalCode: String,
    val isDefault: Boolean = false
)

data class AddPaymentMethodRequest(
    val cardHolder: String,
    val cardNumber: String,
    val cardType: String,
    val expiryMonth: Int,
    val expiryYear: Int,
    val cvv: String,
    val isDefault: Boolean = false
)

data class AddToCartRequest(
    val productId: String,
    val quantity: Int,
    val color: String? = null,
    val storage: String? = null
)

data class UpdateCartRequest(
    val quantity: Int
)

data class PlaceOrderRequest(
    val addressId: String,
    val paymentMethodId: String,
    val shippingMethod: String = "standard"
)
