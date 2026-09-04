package com.shopeasy.app.presentation.screens.auth

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.shopeasy.app.presentation.navigation.Screen
import com.shopeasy.app.presentation.theme.Primary
import com.shopeasy.app.presentation.viewmodel.AuthViewModel
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavHostController, authViewModel: AuthViewModel) {
    val tag = "SplashScreen"

    LaunchedEffect(Unit) {
        Log.d(tag, "SplashScreen LaunchedEffect started")

        // 1. Show splash for 2 seconds
        delay(2000)
        Log.d(tag, "Splash delay finished")

        // 2. Check onboarding
        val isOnboardingCompleted = authViewModel.isOnboardingComplete()
        Log.d(tag, "isOnboardingCompleted = $isOnboardingCompleted")
        if (!isOnboardingCompleted) {
            Log.d(tag, "Onboarding not completed – navigating to Onboarding")
            navController.navigate(Screen.Onboarding.route) {
                popUpTo(Screen.Splash.route) { inclusive = true }
            }
            return@LaunchedEffect
        }

        // 3. Check if token exists locally
        val hasToken = authViewModel.hasToken()
        Log.d(tag, "hasToken = $hasToken")
        if (!hasToken) {
            Log.d(tag, "No token found – navigating to Login")
            navController.navigate(Screen.Login.route) {
                popUpTo(Screen.Splash.route) { inclusive = true }
            }
            return@LaunchedEffect
        }

        // 4. Load token into RetrofitClient
        Log.d(tag, "Loading token into RetrofitClient")
        authViewModel.loadToken()

        // 5. Validate token with backend
        Log.d(tag, "Calling validateTokenAndGetUser()")
        val user = authViewModel.validateTokenAndGetUser()
        Log.d(tag, "validateTokenAndGetUser returned: user = $user")

        // 6. Navigate based on validation result
        if (user != null) {
            Log.d(tag, "User validated – navigating to Home")
            navController.navigate(Screen.Home.route) {
                popUpTo(Screen.Splash.route) { inclusive = true }
            }
        } else {
            Log.e(tag, "User validation failed – navigating to Login")
            navController.navigate(Screen.Login.route) {
                popUpTo(Screen.Splash.route) { inclusive = true }
            }
        }
    }

    // UI (unchanged)
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Primary),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(MaterialTheme.colorScheme.surface, shape = MaterialTheme.shapes.medium),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "🛍️", fontSize = 40.sp)
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "ShopEasy",
                color = MaterialTheme.colorScheme.onPrimary,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Shop the best. Live better.",
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f),
                fontSize = 14.sp
            )
        }
    }
}