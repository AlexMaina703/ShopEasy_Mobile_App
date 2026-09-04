package com.shopeasy.app.presentation.screens.profile

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.shopeasy.app.presentation.components.BottomNavBar
import com.shopeasy.app.presentation.navigation.Screen
import com.shopeasy.app.presentation.theme.Primary
import com.shopeasy.app.presentation.viewmodel.AuthViewModel
import com.shopeasy.app.presentation.viewmodel.ProfileViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    navController: NavHostController,
    profileViewModel: ProfileViewModel,
    authViewModel: AuthViewModel
) {
    // Observe the ViewModel states
    val user = profileViewModel.user
    val localName = profileViewModel.localName
    val localEmail = profileViewModel.localEmail
    val isLoading = profileViewModel.isLoading
    val errorMessage = profileViewModel.errorMessage

    // Load profile from network on first composition
    LaunchedEffect(Unit) {
        profileViewModel.loadProfile()
    }

    // Show error as a Snackbar if present
    if (errorMessage != null) {
        LaunchedEffect(errorMessage) {
            // You could show a Snackbar or Toast; here we just clear after a moment
            // For production, use a SnackbarHost
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profile") },
                actions = {
                    if (isLoading) {
                        CircularProgressIndicator(modifier = Modifier.size(24.dp))
                    }
                }
            )
        },
        bottomBar = {
            BottomNavBar(
                currentRoute = "profile",
                onNavigate = { route -> navController.navigate(route) }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            // User info row – show cached data while network loads
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(bottom = 24.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(70.dp)
                        .clip(CircleShape)
                        .clickable { /* Open avatar picker? */ },
                    contentAlignment = Alignment.Center
                ) {
                    AsyncImage(
                        model = user?.avatarUrl ?: "https://via.placeholder.com/150",
                        contentDescription = "Avatar",
                        modifier = Modifier.fillMaxSize()
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    // Show cached name first, fallback to user.fullName, then "User"
                    Text(
                        text = localName.ifEmpty { user?.fullName ?: "User" },
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = localEmail.ifEmpty { user?.email ?: "" },
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }
            }

            // Profile menu items
            ProfileMenuItem("My Orders", Icons.Default.ShoppingBag) {
                navController.navigate(Screen.Orders.route)
            }
            ProfileMenuItem("Shipping Addresses", Icons.Default.LocationOn) {
                navController.navigate(Screen.Addresses.route)
            }
            ProfileMenuItem("Payment Methods", Icons.Default.CreditCard) {
                navController.navigate(Screen.PaymentMethods.route)
            }
            ProfileMenuItem("Wishlist", Icons.Default.Favorite) {
                navController.navigate(Screen.Wishlist.route)
            }
            ProfileMenuItem("Notifications", Icons.Default.Notifications) {
                navController.navigate(Screen.Notifications.route)
            }
            ProfileMenuItem("Help & Support", Icons.Default.Help) { /* Open support */ }
            ProfileMenuItem("Settings", Icons.Default.Settings) {
                navController.navigate(Screen.Settings.route)
            }
            ProfileMenuItem("Log Out", Icons.Default.ExitToApp) {
                // Logout and clear all local data
                authViewModel.logout()
                // Navigate to Login and clear back stack
                navController.navigate(Screen.Login.route) {
                    popUpTo(0) { inclusive = true }
                }
            }
        }
    }
}

@Composable
fun ProfileMenuItem(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = title, tint = Primary, modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.width(16.dp))
        Text(title, fontSize = 16.sp, modifier = Modifier.weight(1f))
        Icon(Icons.Default.ArrowForward, contentDescription = null, tint = Primary)
    }
    Divider()
}