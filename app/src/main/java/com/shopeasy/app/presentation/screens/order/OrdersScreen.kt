package com.shopeasy.app.presentation.screens.order

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.shopeasy.app.domain.model.Order
import com.shopeasy.app.presentation.components.BottomNavBar
import com.shopeasy.app.presentation.navigation.Screen
import com.shopeasy.app.presentation.theme.Primary
import com.shopeasy.app.presentation.viewmodel.OrderViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrdersScreen(navController: NavHostController, viewModel: OrderViewModel) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("My Orders") }) },
        bottomBar = { BottomNavBar(currentRoute = "orders", onNavigate = { route -> navController.navigate(route) }) }
    ) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(viewModel.orders) { order ->
                OrderCard(order = order, onClick = { navController.navigate(Screen.OrderDetail.createRoute(order.id)) })
            }
        }
    }
}

@Composable
fun OrderCard(order: Order, onClick: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().clickable(onClick = onClick)) {
        Row(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Column {
                Text(order.orderNumber, fontWeight = FontWeight.SemiBold)
                Text("${order.items.size} items • KSh ${order.total.toInt()}", fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                Text(order.status.replaceFirstChar { it.uppercase() }, fontSize = 13.sp, color = Primary)
            }
            Icon(Icons.Default.ArrowForward, contentDescription = null, tint = Primary)
        }
    }
}
