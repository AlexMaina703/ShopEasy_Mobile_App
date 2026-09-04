package com.shopeasy.app.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.shopeasy.app.presentation.screens.auth.*
import com.shopeasy.app.presentation.screens.cart.CartScreen
import com.shopeasy.app.presentation.screens.checkout.CheckoutScreen
import com.shopeasy.app.presentation.screens.checkout.OrderSuccessScreen
import com.shopeasy.app.presentation.screens.home.HomeScreen
import com.shopeasy.app.presentation.screens.order.OrderDetailScreen
import com.shopeasy.app.presentation.screens.order.OrdersScreen
import com.shopeasy.app.presentation.screens.order.TrackOrderScreen
import com.shopeasy.app.presentation.screens.product.*
import com.shopeasy.app.presentation.screens.profile.*
import com.shopeasy.app.presentation.screens.wishlist.WishlistScreen
import com.shopeasy.app.presentation.viewmodel.*
import org.koin.androidx.compose.koinViewModel

@Composable
fun AppNavigation(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = Screen.Splash.route) {
        composable(Screen.Splash.route) {
            val authViewModel: AuthViewModel = koinViewModel()
            SplashScreen(navController, authViewModel)
        }
        composable(Screen.Onboarding.route) {
            val authViewModel: AuthViewModel = koinViewModel()
            OnboardingScreen(navController, authViewModel)
        }
        composable(Screen.Login.route) {
            val authViewModel: AuthViewModel = koinViewModel()
            LoginScreen(navController, authViewModel)
        }
        composable(Screen.Register.route) {
            val authViewModel: AuthViewModel = koinViewModel()
            RegisterScreen(navController, authViewModel)
        }
        composable(Screen.ForgotPassword.route) {
            val authViewModel: AuthViewModel = koinViewModel()
            ForgotPasswordScreen(navController, authViewModel)
        }
        composable(Screen.ResetPassword.route) {
            val authViewModel: AuthViewModel = koinViewModel()
            ResetPasswordScreen(navController, authViewModel)
        }
        composable(Screen.Home.route) {
            val homeViewModel: HomeViewModel = koinViewModel()
            val cartViewModel: CartViewModel = koinViewModel()
            val productViewModel: ProductViewModel = koinViewModel()
            HomeScreen(navController, homeViewModel, cartViewModel, productViewModel)
        }
        composable(Screen.Categories.route) {
            val productViewModel: ProductViewModel = koinViewModel()
            CategoriesScreen(navController, productViewModel)
        }
        composable(route = Screen.ProductList.route, arguments = listOf(
            navArgument("categoryId") { type = NavType.StringType },
            navArgument("categoryName") { type = NavType.StringType }
        )) {
            val productViewModel: ProductViewModel = koinViewModel()
            ProductListScreen(navController, productViewModel,
                it.arguments?.getString("categoryId") ?: "",
                it.arguments?.getString("categoryName") ?: "")
        }
        composable(route = Screen.ProductDetail.route, arguments = listOf(
            navArgument("productId") { type = NavType.StringType }
        )) {
            val productViewModel: ProductViewModel = koinViewModel()
            val cartViewModel: CartViewModel = koinViewModel()
            val wishlistViewModel: WishlistViewModel = koinViewModel()
            ProductDetailScreen(navController, productViewModel, cartViewModel, wishlistViewModel,
                it.arguments?.getString("productId") ?: "")
        }
        composable(Screen.Search.route) {
            val productViewModel: ProductViewModel = koinViewModel()
            SearchScreen(navController, productViewModel)
        }
        composable(Screen.Cart.route) {
            val cartViewModel: CartViewModel = koinViewModel()
            CartScreen(navController, cartViewModel)
        }
        composable(Screen.Checkout.route) {
            val cartViewModel: CartViewModel = koinViewModel()
            val orderViewModel: OrderViewModel = koinViewModel()
            val profileViewModel: ProfileViewModel = koinViewModel()
            CheckoutScreen(navController, cartViewModel, orderViewModel, profileViewModel)
        }
        composable(route = Screen.OrderSuccess.route, arguments = listOf(
            navArgument("orderId") { type = NavType.StringType }
        )) {
            OrderSuccessScreen(navController, it.arguments?.getString("orderId") ?: "")
        }
        composable(Screen.Orders.route) {
            val orderViewModel: OrderViewModel = koinViewModel()
            OrdersScreen(navController, orderViewModel)
        }
        composable(route = Screen.OrderDetail.route, arguments = listOf(
            navArgument("orderId") { type = NavType.StringType }
        )) {
            val orderViewModel: OrderViewModel = koinViewModel()
            OrderDetailScreen(navController, orderViewModel, it.arguments?.getString("orderId") ?: "")
        }
        composable(route = Screen.TrackOrder.route, arguments = listOf(
            navArgument("orderId") { type = NavType.StringType }
        )) {
            val orderViewModel: OrderViewModel = koinViewModel()
            TrackOrderScreen(navController, orderViewModel, it.arguments?.getString("orderId") ?: "")
        }
        composable(Screen.Wishlist.route) {
            val wishlistViewModel: WishlistViewModel = koinViewModel()
            WishlistScreen(navController, wishlistViewModel)
        }
        composable(Screen.Notifications.route) {
            val notificationViewModel: NotificationViewModel = koinViewModel()
            NotificationsScreen(navController, notificationViewModel)
        }
        composable(Screen.Profile.route) {
            val profileViewModel: ProfileViewModel = koinViewModel()
            val authViewModel: AuthViewModel = koinViewModel()
            ProfileScreen(navController, profileViewModel, authViewModel)
        }
        composable(Screen.Addresses.route) {
            val profileViewModel: ProfileViewModel = koinViewModel()
            AddressesScreen(navController, profileViewModel)
        }
        composable(Screen.AddAddress.route) {
            val profileViewModel: ProfileViewModel = koinViewModel()
            AddAddressScreen(navController, profileViewModel)
        }
        composable(Screen.PaymentMethods.route) {
            val profileViewModel: ProfileViewModel = koinViewModel()
            PaymentMethodsScreen(navController, profileViewModel)
        }
        composable(Screen.AddPaymentMethod.route) {
            val profileViewModel: ProfileViewModel = koinViewModel()
            AddPaymentMethodScreen(navController, profileViewModel)
        }
        composable(Screen.Settings.route) { SettingsScreen(navController) }
    }
}
