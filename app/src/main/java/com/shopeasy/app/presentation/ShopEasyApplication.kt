package com.shopeasy.app.presentation

import android.app.Application
import com.shopeasy.app.di.appModule
import com.shopeasy.app.di.repositoryModule
import com.shopeasy.app.di.useCaseModule
import com.shopeasy.app.di.viewModelModule
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.koin.android.ext.android.get
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class ShopEasyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@ShopEasyApplication)
            modules(appModule, repositoryModule, useCaseModule, viewModelModule)
        }

        CoroutineScope(Dispatchers.IO).launch {
            get<com.shopeasy.app.domain.repository.AuthRepository>().loadToken()
        }
    }
}
