package com.shopeasy.app.presentation.screens.auth

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.shopeasy.app.presentation.navigation.Screen
import com.shopeasy.app.presentation.theme.Primary
import com.shopeasy.app.presentation.viewmodel.AuthViewModel
import kotlinx.coroutines.launch

@Composable
fun OnboardingScreen(
    navController: NavHostController,
    authViewModel: AuthViewModel
) {
    val tag = "OnboardingScreen"
    val scope = rememberCoroutineScope()

    Log.d(tag, "OnboardingScreen composable started")

    val pages = listOf(
        OnboardingPage("Discover Amazing Products", "Explore top deals curated just for you.", "🎧"),
        OnboardingPage("Fast & Secure Checkout", "Enjoy a smooth and safe shopping experience.", "🔒"),
        OnboardingPage("Track Your Orders", "Stay updated with real-time order tracking.", "📦")
    )
    var currentPage by remember { mutableIntStateOf(0) }

    suspend fun completeOnboarding() {
        Log.d(tag, "completeOnboarding called")
        authViewModel.setOnboardingCompleted()
        Log.d(tag, "onboarding completed flag set")
        navController.navigate(Screen.Login.route) {
            popUpTo(Screen.Onboarding.route) { inclusive = true }
        }
    }

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            Box(
                modifier = Modifier
                    .size(200.dp)
                    .background(Primary.copy(alpha = 0.1f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(text = pages[currentPage].emoji, fontSize = 80.sp)
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = pages[currentPage].title,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = pages[currentPage].description,
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                )
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.padding(bottom = 32.dp)
                ) {
                    pages.forEachIndexed { index, _ ->
                        Box(
                            modifier = Modifier
                                .padding(horizontal = 4.dp)
                                .size(if (index == currentPage) 24.dp else 8.dp, 8.dp)
                                .background(
                                    if (index == currentPage) Primary else Primary.copy(alpha = 0.3f),
                                    CircleShape
                                )
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    TextButton(
                        onClick = {
                            Log.d(tag, "Skip clicked")
                            scope.launch { completeOnboarding() }
                        }
                    ) {
                        Text("Skip", color = Primary)
                    }

                    Button(
                        onClick = {
                            if (currentPage < pages.size - 1) {
                                currentPage++
                            } else {
                                Log.d(tag, "Get Started clicked")
                                scope.launch { completeOnboarding() }
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Primary),
                        shape = MaterialTheme.shapes.medium
                    ) {
                        Text(if (currentPage < pages.size - 1) "Next" else "Get Started")
                    }
                }
            }
        }
    }
}

data class OnboardingPage(val title: String, val description: String, val emoji: String)