package com.shopeasy.app.presentation.screens.auth

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.shopeasy.app.presentation.theme.Primary
import com.shopeasy.app.presentation.theme.Surface
import com.shopeasy.app.presentation.viewmodel.AuthViewModel
import kotlinx.coroutines.flow.collectLatest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ForgotPasswordScreen(navController: NavHostController, viewModel: AuthViewModel) {
    var email by remember { mutableStateOf("") }
    LaunchedEffect(Unit) {
        viewModel.authSuccess.collectLatest { success -> if (success) navController.popBackStack() }
    }
    Scaffold(topBar = { TopAppBar(title = { Text("Forgot Password") }, navigationIcon = { IconButton(onClick = { navController.popBackStack() }) { Text("←", fontSize = 24.sp) } }) }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 24.dp).verticalScroll(rememberScrollState()), horizontalAlignment = Alignment.CenterHorizontally) {
            Spacer(modifier = Modifier.height(40.dp))
            Text("Forgot Password?", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text("No worries! Enter your email and we'll send you reset instructions.", fontSize = 14.sp, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f), modifier = Modifier.padding(top = 8.dp, bottom = 32.dp))
            OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email), singleLine = true)
            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = { viewModel.forgotPassword(email) }, modifier = Modifier.fillMaxWidth().height(50.dp), colors = ButtonDefaults.buttonColors(containerColor = Primary), shape = MaterialTheme.shapes.medium, enabled = !viewModel.isLoading) {
                if (viewModel.isLoading) CircularProgressIndicator(color = Surface, modifier = Modifier.size(24.dp)) else Text("Send Reset Link", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            }
            viewModel.errorMessage?.let { Text(text = it, color = MaterialTheme.colorScheme.error, fontSize = 14.sp, modifier = Modifier.padding(top = 12.dp)) }
        }
    }
}
