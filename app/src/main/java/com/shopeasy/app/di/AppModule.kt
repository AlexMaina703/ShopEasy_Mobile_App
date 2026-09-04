package com.shopeasy.app.di

import android.content.Context
import com.shopeasy.app.data.local.DataStoreManager
import com.shopeasy.app.data.repository.*
import com.shopeasy.app.domain.repository.*
import com.shopeasy.app.domain.usecase.*
import com.shopeasy.app.presentation.viewmodel.*
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single { DataStoreManager(androidContext()) }
}

val repositoryModule = module {
    single<AuthRepository> { AuthRepositoryImpl(get()) }
    single<UserRepository> { UserRepositoryImpl() }
    single<ProductRepository> { ProductRepositoryImpl() }
    single<CartRepository> { CartRepositoryImpl() }
    single<OrderRepository> { OrderRepositoryImpl() }
    single<WishlistRepository> { WishlistRepositoryImpl() }
    single<NotificationRepository> { NotificationRepositoryImpl() }
}

val useCaseModule = module {
    // Auth
    single { RegisterUseCase(get()) }
    single { LoginUseCase(get()) }
    single { SocialLoginUseCase(get()) }
    single { ForgotPasswordUseCase(get()) }
    single { ResetPasswordUseCase(get()) }
    single { LogoutUseCase(get()) }
    single { CheckAuthUseCase(get()) }

    // Product
    single { GetProductsUseCase(get()) }
    single { GetFeaturedProductsUseCase(get()) }
    single { GetProductDetailUseCase(get()) }
    single { GetRelatedProductsUseCase(get()) }
    single { GetCategoriesUseCase(get()) }

    // Cart
    single { GetCartUseCase(get()) }
    single { AddToCartUseCase(get()) }
    single { UpdateCartItemUseCase(get()) }
    single { RemoveFromCartUseCase(get()) }
    single { ClearCartUseCase(get()) }

    // Order
    single { GetOrdersUseCase(get()) }
    single { PlaceOrderUseCase(get()) }
    single { GetOrderDetailUseCase(get()) }
    single { TrackOrderUseCase(get()) }

    // User
    single { GetProfileUseCase(get()) }
    single { UpdateProfileUseCase(get()) }
    single { GetAddressesUseCase(get()) }
    single { AddAddressUseCase(get()) }
    single { DeleteAddressUseCase(get()) }
    single { GetPaymentMethodsUseCase(get()) }
    single { AddPaymentMethodUseCase(get()) }
    single { DeletePaymentMethodUseCase(get()) }

    // Wishlist
    single { GetWishlistUseCase(get()) }
    single { AddToWishlistUseCase(get()) }
    single { RemoveFromWishlistUseCase(get()) }

    // Notification
    single { GetNotificationsUseCase(get()) }
    single { GetUnreadCountUseCase(get()) }
    single { MarkNotificationReadUseCase(get()) }
    single { MarkAllNotificationsReadUseCase(get()) }
    single { DeleteNotificationUseCase(get()) }
}

val viewModelModule = module {
    viewModel { AuthViewModel(get(), get(), get(), get(), get(), get(), get(), get()) }
    viewModel { HomeViewModel(get(), get(), get()) }
    viewModel { ProductViewModel(get(), get(), get(), get()) }
    viewModel { CartViewModel(get(), get(), get(), get(), get()) }
    viewModel { OrderViewModel(get(), get(), get(), get()) }
    viewModel { ProfileViewModel(get(), get(), get(), get(), get(), get(), get(), get(), get()) }
    viewModel { WishlistViewModel(get(), get(), get()) }
    viewModel { NotificationViewModel(get(), get(), get(), get(), get()) }
}
