package com.shopeasy.app.presentation.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Onboarding : Screen("onboarding")
    object Login : Screen("login")
    object Register : Screen("register")
    object ForgotPassword : Screen("forgot_password")
    object ResetPassword : Screen("reset_password")
    object Home : Screen("home")
    object Categories : Screen("categories")
    object ProductList : Screen("product_list/{categoryId}/{categoryName}") {
        fun createRoute(categoryId: String, categoryName: String) = "product_list/$categoryId/$categoryName"
    }
    object ProductDetail : Screen("product_detail/{productId}") {
        fun createRoute(productId: String) = "product_detail/$productId"
    }
    object Search : Screen("search")
    object Filters : Screen("filters")
    object Cart : Screen("cart")
    object Checkout : Screen("checkout")
    object OrderSuccess : Screen("order_success/{orderId}") {
        fun createRoute(orderId: String) = "order_success/$orderId"
    }
    object Orders : Screen("orders")
    object OrderDetail : Screen("order_detail/{orderId}") {
        fun createRoute(orderId: String) = "order_detail/$orderId"
    }
    object TrackOrder : Screen("track_order/{orderId}") {
        fun createRoute(orderId: String) = "track_order/$orderId"
    }
    object Wishlist : Screen("wishlist")
    object Notifications : Screen("notifications")
    object Profile : Screen("profile")
    object Addresses : Screen("addresses")
    object AddAddress : Screen("add_address")
    object PaymentMethods : Screen("payment_methods")
    object AddPaymentMethod : Screen("add_payment_method")
    object Settings : Screen("settings")
}
