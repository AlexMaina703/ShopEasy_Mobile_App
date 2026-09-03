package com.shopeasy.app.presentation.screens.product

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.shopeasy.app.presentation.components.ProductCardHorizontal
import com.shopeasy.app.presentation.navigation.Screen
import com.shopeasy.app.presentation.viewmodel.ProductViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(navController: NavHostController, viewModel: ProductViewModel) {
    var query by remember { mutableStateOf("") }
    LaunchedEffect(query) { if (query.length > 2) viewModel.loadProducts(search = query) }
    Scaffold(
        topBar = {
            TopAppBar(title = { OutlinedTextField(value = query, onValueChange = { query = it }, placeholder = { Text("Search...") }, singleLine = true, modifier = Modifier.fillMaxWidth()) },
                navigationIcon = { IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.Default.ArrowBack, contentDescription = "Back") } })
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(viewModel.products) { product ->
                ProductCardHorizontal(product = product, onClick = { navController.navigate(Screen.ProductDetail.createRoute(product.id)) })
            }
        }
    }
}
