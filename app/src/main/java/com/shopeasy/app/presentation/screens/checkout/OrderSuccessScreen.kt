package com.shopeasy.app.presentation.screens.checkout

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.shopeasy.app.presentation.navigation.Screen
import com.shopeasy.app.presentation.theme.Primary

@Composable
fun OrderSuccessScreen(navController: NavHostController, orderId: String) {
    Column(modifier = Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Icon(imageVector = Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF4CAF50), modifier = Modifier.size(100.dp))
        Spacer(modifier = Modifier.height(24.dp))
        Text("Order Placed!", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("Thank you! Your order has been placed successfully.", fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f), modifier = Modifier.padding(top = 8.dp, bottom = 32.dp))
        Button(onClick = { navController.navigate(Screen.TrackOrder.createRoute(orderId)) }, modifier = Modifier.fillMaxWidth().height(50.dp), colors = ButtonDefaults.buttonColors(containerColor = Primary)) { Text("Track Order") }
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedButton(onClick = { navController.navigate(Screen.Home.route) { popUpTo(0) { inclusive = true } } }, modifier = Modifier.fillMaxWidth().height(50.dp)) { Text("Continue Shopping") }
    }
}
