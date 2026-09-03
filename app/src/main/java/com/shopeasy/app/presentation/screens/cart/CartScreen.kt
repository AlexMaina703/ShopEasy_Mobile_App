package com.shopeasy.app.presentation.screens.cart

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.shopeasy.app.presentation.components.BottomNavBar
import com.shopeasy.app.presentation.navigation.Screen
import com.shopeasy.app.presentation.theme.Primary
import com.shopeasy.app.presentation.viewmodel.CartViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(navController: NavHostController, viewModel: CartViewModel) {
    val cart = viewModel.cart
    Scaffold(
        topBar = { TopAppBar(title = { Text("Cart") }, actions = { TextButton(onClick = { viewModel.clearCart() }) { Text("Clear", color = Primary) } }) },
        bottomBar = {
            Column {
                if (cart != null && cart.items.isNotEmpty()) {
                    Button(onClick = { navController.navigate(Screen.Checkout.route) }, modifier = Modifier.fillMaxWidth().padding(16.dp).height(50.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Primary), shape = MaterialTheme.shapes.medium) {
                        Text("Checkout (${cart.items.size} items)")
                    }
                }
                BottomNavBar(currentRoute = "cart", onNavigate = { route -> navController.navigate(route) }, cartItemCount = cart?.itemCount ?: 0)
            }
        }
    ) { padding ->
        if (cart == null || cart.items.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Your cart is empty", fontSize = 16.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
            }
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(cart.items) { item ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            AsyncImage(model = item.product.images.firstOrNull(), contentDescription = item.product.name, modifier = Modifier.size(80.dp))
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(item.product.name, fontWeight = FontWeight.SemiBold)
                                Text("KSh ${item.product.price.toInt()}", color = Primary)
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    IconButton(onClick = { if (item.quantity > 1) viewModel.updateQuantity(item.id, item.quantity - 1) }) { Icon(Icons.Default.Remove, contentDescription = null) }
                                    Text(item.quantity.toString())
                                    IconButton(onClick = { viewModel.updateQuantity(item.id, item.quantity + 1) }) { Icon(Icons.Default.Add, contentDescription = null) }
                                }
                            }
                            IconButton(onClick = { viewModel.removeFromCart(item.id) }) { Icon(Icons.Default.Delete, contentDescription = "Remove", tint = MaterialTheme.colorScheme.error) }
                        }
                    }
                }
                item {
                    Column(modifier = Modifier.padding(top = 16.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { Text("Subtotal"); Text("KSh ${cart.subtotal.toInt()}") }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { Text("Shipping"); Text("KSh ${cart.shipping.toInt()}") }
                        Divider(modifier = Modifier.padding(vertical = 8.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Total", fontWeight = FontWeight.Bold)
                            Text("KSh ${cart.total.toInt()}", fontWeight = FontWeight.Bold, color = Primary)
                        }
                    }
                }
            }
        }
    }
}
