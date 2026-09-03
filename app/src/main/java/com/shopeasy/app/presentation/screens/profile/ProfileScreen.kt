package com.shopeasy.app.presentation.screens.profile

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
fun ProfileScreen(navController: NavHostController, profileViewModel: ProfileViewModel, authViewModel: AuthViewModel) {
    val user = profileViewModel.user
    LaunchedEffect(Unit) { profileViewModel.loadProfile() }
    Scaffold(
        topBar = { TopAppBar(title = { Text("Profile") }) },
        bottomBar = { BottomNavBar(currentRoute = "profile", onNavigate = { route -> navController.navigate(route) }) }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 24.dp)) {
                Box(modifier = Modifier.size(70.dp).clip(CircleShape).clickable { }, contentAlignment = Alignment.Center) {
                    AsyncImage(model = user?.avatarUrl ?: "https://via.placeholder.com/150", contentDescription = "Avatar", modifier = Modifier.fillMaxSize())
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(user?.fullName ?: "User", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Text(user?.email ?: "", fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                }
            }
            ProfileMenuItem("My Orders", Icons.Default.ShoppingBag) { navController.navigate(Screen.Orders.route) }
            ProfileMenuItem("Shipping Addresses", Icons.Default.LocationOn) { navController.navigate(Screen.Addresses.route) }
            ProfileMenuItem("Payment Methods", Icons.Default.CreditCard) { navController.navigate(Screen.PaymentMethods.route) }
            ProfileMenuItem("Wishlist", Icons.Default.Favorite) { navController.navigate(Screen.Wishlist.route) }
            ProfileMenuItem("Notifications", Icons.Default.Notifications) { navController.navigate(Screen.Notifications.route) }
            ProfileMenuItem("Help & Support", Icons.Default.Help) { }
            ProfileMenuItem("Settings", Icons.Default.Settings) { navController.navigate(Screen.Settings.route) }
            ProfileMenuItem("Log Out", Icons.Default.ExitToApp) {
                authViewModel.logout()
                navController.navigate(Screen.Login.route) { popUpTo(0) { inclusive = true } }
            }
        }
    }
}

@Composable
fun ProfileMenuItem(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Row(modifier = Modifier.fillMaxWidth().clickable(onClick = onClick).padding(vertical = 16.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = title, tint = Primary, modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.width(16.dp))
        Text(title, fontSize = 16.sp, modifier = Modifier.weight(1f))
        Icon(Icons.Default.ArrowForward, contentDescription = null, tint = Primary)
    }
    Divider()
}
