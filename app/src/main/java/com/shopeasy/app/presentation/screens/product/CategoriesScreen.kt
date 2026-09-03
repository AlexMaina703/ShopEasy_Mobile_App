package com.shopeasy.app.presentation.screens.product

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.shopeasy.app.presentation.components.BottomNavBar
import com.shopeasy.app.presentation.navigation.Screen
import com.shopeasy.app.presentation.theme.Primary
import com.shopeasy.app.presentation.viewmodel.ProductViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriesScreen(navController: NavHostController, viewModel: ProductViewModel) {
    LaunchedEffect(Unit) { viewModel.loadCategories() }
    Scaffold(
        topBar = { TopAppBar(title = { Text("Categories") }) },
        bottomBar = { BottomNavBar(currentRoute = "categories", onNavigate = { route -> navController.navigate(route) }) }
    ) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(viewModel.categories) { category ->
                Card(modifier = Modifier.fillMaxWidth().height(80.dp), onClick = { navController.navigate(Screen.ProductList.createRoute(category.id, category.name)) }) {
                    Row(modifier = Modifier.fillMaxSize().padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                        Column {
                            Text(category.name, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                            category.description?.let { Text(it, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)) }
                        }
                        Icon(Icons.Default.ArrowForward, contentDescription = null, tint = Primary)
                    }
                }
            }
        }
    }
}
