package com.shopeasy.app.presentation.screens.product

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.shopeasy.app.presentation.navigation.Screen
import com.shopeasy.app.presentation.theme.Primary
import com.shopeasy.app.presentation.viewmodel.CartViewModel
import com.shopeasy.app.presentation.viewmodel.ProductViewModel
import com.shopeasy.app.presentation.viewmodel.WishlistViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailScreen(navController: NavHostController, productViewModel: ProductViewModel, cartViewModel: CartViewModel, wishlistViewModel: WishlistViewModel, productId: String) {
    LaunchedEffect(productId) { productViewModel.loadProductDetail(productId); productViewModel.loadRelatedProducts(productId) }
    val product = productViewModel.currentProduct
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Product Details") }, navigationIcon = { IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.Default.ArrowBack, contentDescription = "Back") } },
                actions = { IconButton(onClick = { }) { Icon(Icons.Default.Share, contentDescription = "Share") } })
        }
    ) { padding ->
        if (productViewModel.isLoading || product == null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = Primary) }
        } else {
            Column(modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState())) {
                Box(modifier = Modifier.height(300.dp)) {
                    AsyncImage(model = product.images.firstOrNull(), contentDescription = product.name, modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                }
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text(text = product.name, fontSize = 22.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                        IconButton(onClick = { wishlistViewModel.addToWishlist(product.id) }) { Icon(Icons.Default.FavoriteBorder, contentDescription = "Wishlist", tint = Primary) }
                    }
                    Text(text = product.brand, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFC107))
                        Text(" ${product.rating ?: 0.0} (${product.reviewCount ?: 0} reviews)", fontSize = 14.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("${product.stock} in stock", fontSize = 14.sp, color = Color(0xFF4CAF50))
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("KSh ${product.price.toInt()}", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Primary)
                    product.description?.let {
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("Description", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                        Text(it, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                    }
                    Spacer(modifier = Modifier.height(24.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        OutlinedButton(onClick = { cartViewModel.addToCart(product.id, 1) }, modifier = Modifier.weight(1f), shape = RoundedCornerShape(8.dp)) { Text("Add to Cart") }
                        Button(onClick = { cartViewModel.addToCart(product.id, 1); navController.navigate(Screen.Cart.route) }, modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = Primary), shape = RoundedCornerShape(8.dp)) { Text("Buy Now") }
                    }
                }
            }
        }
    }
}
