package com.shopeasy.app.presentation.screens.checkout

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.shopeasy.app.presentation.navigation.Screen
import com.shopeasy.app.presentation.theme.Primary
import com.shopeasy.app.presentation.viewmodel.CartViewModel
import com.shopeasy.app.presentation.viewmodel.OrderViewModel
import com.shopeasy.app.presentation.viewmodel.ProfileViewModel
import kotlinx.coroutines.flow.collectLatest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(navController: NavHostController, cartViewModel: CartViewModel, orderViewModel: OrderViewModel, profileViewModel: ProfileViewModel) {
    val addresses = profileViewModel.addresses
    val paymentMethods = profileViewModel.paymentMethods
    var selectedAddress by remember { mutableStateOf(addresses.firstOrNull()) }
    var selectedPayment by remember { mutableStateOf(paymentMethods.firstOrNull()) }
    var shippingMethod by remember { mutableStateOf("standard") }

    LaunchedEffect(Unit) { profileViewModel.loadAddresses(); profileViewModel.loadPaymentMethods() }
    LaunchedEffect(Unit) {
        orderViewModel.orderPlaced.collectLatest { order ->
            navController.navigate(Screen.OrderSuccess.createRoute(order.id)) { popUpTo(Screen.Cart.route) { inclusive = true } }
        }
    }

    Scaffold(topBar = { TopAppBar(title = { Text("Checkout") }, navigationIcon = { IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.Default.ArrowBack, contentDescription = "Back") } }) }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp)) {
            Text("Shipping Address", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(8.dp))
            addresses.forEach { address ->
                Row(modifier = Modifier.fillMaxWidth().selectable(selected = selectedAddress?.id == address.id, onClick = { selectedAddress = address }).padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(selected = selectedAddress?.id == address.id, onClick = { selectedAddress = address })
                    Column(modifier = Modifier.padding(start = 8.dp)) {
                        Text(address.label, fontWeight = FontWeight.SemiBold)
                        Text("${address.address}, ${address.city}")
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                "Payment Method",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            paymentMethods.forEach { payment ->

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .selectable(
                            selected = selectedPayment?.id == payment.id,
                            onClick = {
                                selectedPayment = payment
                            }
                        )
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    RadioButton(
                        selected = selectedPayment?.id == payment.id,
                        onClick = {
                            selectedPayment = payment
                        }
                    )

                    Column(
                        modifier = Modifier.padding(start = 8.dp)
                    ) {
                        Text(
                            "${payment.cardType} •••• ${payment.lastFour}"
                        )

                        Text(
                            "${payment.provider} • ${payment.expiryMonth}/${payment.expiryYear}"
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text("Delivery Method", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Row(verticalAlignment = Alignment.CenterVertically) { RadioButton(selected = shippingMethod == "standard", onClick = { shippingMethod = "standard" }); Text("Standard Delivery (3-5 days)") }
            Row(verticalAlignment = Alignment.CenterVertically) { RadioButton(selected = shippingMethod == "express", onClick = { shippingMethod = "express" }); Text("Express Delivery (1-2 days)") }
            Spacer(modifier = Modifier.height(24.dp))
            cartViewModel.cart?.let {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { Text("Subtotal"); Text("KSh ${it.subtotal.toInt()}") }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { Text("Shipping"); Text("KSh ${it.shipping.toInt()}") }
                Divider(modifier = Modifier.padding(vertical = 8.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { Text("Total", fontWeight = FontWeight.Bold); Text("KSh ${it.total.toInt()}", fontWeight = FontWeight.Bold, color = Primary) }
            }
            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = { selectedAddress?.id?.let { addrId -> selectedPayment?.id?.let { payId -> orderViewModel.placeOrder(addrId, payId, shippingMethod) } } },
                modifier = Modifier.fillMaxWidth().height(50.dp), colors = ButtonDefaults.buttonColors(containerColor = Primary),
                enabled = selectedAddress != null && selectedPayment != null && !orderViewModel.isLoading) {
                if (orderViewModel.isLoading) CircularProgressIndicator(color = MaterialTheme.colorScheme.onPrimary) else Text("Place Order")
            }
        }
    }
}
