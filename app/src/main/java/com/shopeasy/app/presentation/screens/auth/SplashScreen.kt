package com.shopeasy.app.presentation.screens.auth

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
import kotlinx.coroutines.flow.firstOrNull

@Composable
fun SplashScreen(navController: NavHostController, authViewModel: AuthViewModel) {
    LaunchedEffect(Unit) {
        delay(2000)

        val isLoggedIn = authViewModel.checkAuthState()
        val isOnboardingCompleted = authViewModel.isOnboardingCompleted.firstOrNull() ?: false

        when {
            isLoggedIn -> {
                navController.navigate(Screen.Home.route) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            }
            isOnboardingCompleted -> {
                navController.navigate(Screen.Login.route) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            }
            else -> {
                navController.navigate(Screen.Onboarding.route) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(Primary), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(modifier = Modifier.size(80.dp).background(MaterialTheme.colorScheme.surface, shape = MaterialTheme.shapes.medium), contentAlignment = Alignment.Center) {
                Text(text = "🛍️", fontSize = 40.sp)
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "ShopEasy", color = MaterialTheme.colorScheme.onPrimary, fontSize = 32.sp, fontWeight = FontWeight.Bold)
            Text(text = "Shop the best. Live better.", color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f), fontSize = 14.sp)
        }
    }
}