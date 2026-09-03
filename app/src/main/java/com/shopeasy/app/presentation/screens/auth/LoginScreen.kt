package com.shopeasy.app.presentation.screens.auth

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.shopeasy.app.presentation.navigation.Screen
import com.shopeasy.app.presentation.theme.Primary
import com.shopeasy.app.presentation.theme.Surface
import com.shopeasy.app.presentation.viewmodel.AuthViewModel
import kotlinx.coroutines.flow.collectLatest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(navController: NavHostController, viewModel: AuthViewModel) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.authSuccess.collectLatest { success ->
            if (success) navController.navigate(Screen.Home.route) { popUpTo(Screen.Login.route) { inclusive = true } }
        }
    }

    Scaffold(topBar = { TopAppBar(title = { Text("") }) }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 24.dp).verticalScroll(rememberScrollState()), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Welcome Back", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
            Text("Login to continue", fontSize = 14.sp, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f), modifier = Modifier.padding(top = 4.dp, bottom = 32.dp))
            OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email or Phone") }, modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next), singleLine = true)
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(value = password, onValueChange = { password = it }, label = { Text("Password") }, modifier = Modifier.fillMaxWidth(),
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Done),
                trailingIcon = {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff, contentDescription = null)
                    }
                }, singleLine = true)
            Row(modifier = Modifier.fillMaxWidth().padding(top = 8.dp), horizontalArrangement = Arrangement.End) {
                Text("Forgot Password?", color = Primary, fontSize = 14.sp, modifier = Modifier.clickable { navController.navigate(Screen.ForgotPassword.route) })
            }
            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = { viewModel.login(email, password) }, modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Primary), shape = MaterialTheme.shapes.medium, enabled = !viewModel.isLoading) {
                if (viewModel.isLoading) CircularProgressIndicator(color = Surface, modifier = Modifier.size(24.dp))
                else Text("Login", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            }
            viewModel.errorMessage?.let { Text(text = it, color = MaterialTheme.colorScheme.error, fontSize = 14.sp, modifier = Modifier.padding(top = 12.dp)) }
            Spacer(modifier = Modifier.height(24.dp))
            Text("or continue with", fontSize = 14.sp, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f))
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                SocialButton("G") {}; Spacer(modifier = Modifier.width(16.dp))
                SocialButton("🍎") {}; Spacer(modifier = Modifier.width(16.dp))
                SocialButton("f") {}
            }
            Spacer(modifier = Modifier.height(32.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                Text("Don't have an account? ", fontSize = 14.sp)
                Text("Sign Up", color = Primary, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.clickable { navController.navigate(Screen.Register.route) })
            }
        }
    }
}

@Composable
fun SocialButton(text: String, onClick: () -> Unit) {
    Surface(modifier = Modifier.size(50.dp).clip(CircleShape).clickable(onClick = onClick), shape = CircleShape, tonalElevation = 2.dp) {
        Box(contentAlignment = Alignment.Center) { Text(text, fontSize = 20.sp) }
    }
}
