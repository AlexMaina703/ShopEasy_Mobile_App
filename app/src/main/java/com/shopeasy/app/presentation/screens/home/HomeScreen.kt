package com.shopeasy.app.presentation.screens.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.shopeasy.app.presentation.components.BottomNavBar
import com.shopeasy.app.presentation.components.CategoryChip
import com.shopeasy.app.presentation.components.LoadingIndicator
import com.shopeasy.app.presentation.components.ProductCard
import com.shopeasy.app.presentation.navigation.Screen
import com.shopeasy.app.presentation.theme.Primary
import com.shopeasy.app.presentation.viewmodel.CartViewModel
import com.shopeasy.app.presentation.viewmodel.HomeViewModel
import com.shopeasy.app.presentation.viewmodel.ProductViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavHostController, homeViewModel: HomeViewModel, cartViewModel: CartViewModel, productViewModel: ProductViewModel) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Column { Text("ShopEasy", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Primary) } },
                actions = { IconButton(onClick = { navController.navigate(Screen.Notifications.route) }) { Icon(Icons.Default.Notifications, contentDescription = "Notifications") } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        },
        bottomBar = {
            BottomNavBar(currentRoute = "home", onNavigate = { route -> if (route != "home") navController.navigate(route) },
                cartItemCount = cartViewModel.cart?.itemCount ?: 0)
        }
    ) { padding ->
        if (homeViewModel.isLoading) LoadingIndicator()
        else {
            LazyColumn(modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp)) {
                item {
                    OutlinedTextField(value = "", onValueChange = {}, modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp).clickable { navController.navigate(Screen.Search.route) },
                        placeholder = { Text("Search products...") }, leadingIcon = { Icon(Icons.Default.Search, null) }, readOnly = true, singleLine = true)
                }
                item { Text("Categories", fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(vertical = 8.dp)) }
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.padding(vertical = 8.dp)) {
                        items(homeViewModel.categories) { category ->
                            CategoryChip(name = category.name, onClick = { navController.navigate(Screen.ProductList.createRoute(category.id, category.name)) })
                        }
                    }
                }
                item {
                    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("Featured Products", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        TextButton(onClick = { }) { Text("See All", color = Primary) }
                    }
                }
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.padding(vertical = 8.dp)) {
                        items(homeViewModel.featuredProducts) { product ->
                            ProductCard(product = product, onClick = { navController.navigate(Screen.ProductDetail.createRoute(product.id)) },
                                onAddToCart = { cartViewModel.addToCart(product.id, 1) })
                        }
                    }
                }
            }
        }
    }
}
