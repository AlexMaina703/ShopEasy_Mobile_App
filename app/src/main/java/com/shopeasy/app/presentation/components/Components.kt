package com.shopeasy.app.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.shopeasy.app.domain.model.Product
import com.shopeasy.app.presentation.theme.Primary
import com.shopeasy.app.presentation.theme.Surface
import com.shopeasy.app.presentation.theme.TextSecondary

@Composable
fun ProductCard(product: Product, onClick: () -> Unit, onAddToCart: () -> Unit = {}, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.width(160.dp).clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column {
            Box(modifier = Modifier.height(140.dp)) {
                AsyncImage(
                    model = product.images.firstOrNull(), contentDescription = product.name,
                    modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop
                )
                if (product.discountPercent != null && product.discountPercent > 0) {
                    Box(modifier = Modifier.padding(8.dp).background(Primary, RoundedCornerShape(4.dp)).padding(horizontal = 6.dp, vertical = 2.dp)) {
                        Text("-${product.discountPercent}%", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
            Column(modifier = Modifier.padding(12.dp)) {
                Text(product.name, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(product.brand, fontSize = 11.sp, color = TextSecondary)
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("KSh ${product.price.toInt()}", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Primary)
                    product.originalPrice?.let {
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("KSh ${it.toInt()}", fontSize = 11.sp, color = TextSecondary, textDecoration = TextDecoration.LineThrough)
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFC107), modifier = Modifier.size(14.dp))
                    Text("${product.rating ?: 0.0} (${product.reviewCount ?: 0})", fontSize = 11.sp, color = TextSecondary)
                }
            }
        }
    }
}

@Composable
fun ProductCardHorizontal(product: Product, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(modifier = Modifier.padding(12.dp)) {
            AsyncImage(
                model = product.images.firstOrNull() ?: "", contentDescription = product.name,
                modifier = Modifier.size(80.dp).clip(RoundedCornerShape(8.dp)), contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(product.name, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(product.brand, fontSize = 12.sp, color = TextSecondary)
                Spacer(modifier = Modifier.height(4.dp))
                Text("KSh ${product.price.toInt()}", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Primary)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFC107), modifier = Modifier.size(14.dp))
                    Text("${product.rating ?: 0.0} (${product.reviewCount ?: 0})", fontSize = 11.sp, color = TextSecondary)
                }
            }
        }
    }
}

@Composable
fun CategoryChip(name: String, icon: String = "📱", isSelected: Boolean = false, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable(onClick = onClick)) {
        Box(modifier = Modifier.size(60.dp).background(if (isSelected) Primary.copy(alpha = 0.15f) else Surface, CircleShape), contentAlignment = Alignment.Center) {
            Text(text = icon, fontSize = 24.sp)
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = name, fontSize = 12.sp, fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal, color = if (isSelected) Primary else TextSecondary)
    }
}

@Composable
fun BottomNavBar(currentRoute: String, onNavigate: (String) -> Unit, cartItemCount: Int = 0) {
    NavigationBar(containerColor = Surface) {
        val items = listOf(
            Triple("home", Icons.Default.Home, "Home"),
            Triple("categories", Icons.Default.Category, "Categories"),
            Triple("cart", Icons.Default.ShoppingCart, "Cart"),
            Triple("orders", Icons.Default.ShoppingBag, "Orders"),
            Triple("profile", Icons.Default.Person, "Profile")
        )
        items.forEach { (route, icon, label) ->
            val isSelected = currentRoute == route || currentRoute.startsWith(route)
            NavigationBarItem(
                icon = {
                    BadgedBox(badge = { if (route == "cart" && cartItemCount > 0) Badge { Text(cartItemCount.toString()) } }) {
                        Icon(imageVector = icon, contentDescription = label)
                    }
                },
                label = { Text(label) },
                selected = isSelected,
                onClick = { onNavigate(route) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Primary, selectedTextColor = Primary, indicatorColor = Primary.copy(alpha = 0.1f)
                )
            )
        }
    }
}

@Composable
fun LoadingIndicator() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator(color = Primary)
    }
}

@Composable
fun ErrorMessage(message: String, onRetry: () -> Unit = {}) {
    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text(text = message, color = MaterialTheme.colorScheme.error)
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = onRetry, colors = ButtonDefaults.buttonColors(containerColor = Primary)) { Text("Retry") }
    }
}
