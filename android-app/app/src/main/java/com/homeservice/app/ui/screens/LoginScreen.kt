package com.homeservice.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.homeservice.app.data.model.LoginResponse
import com.homeservice.app.ui.components.PrimaryLoading
import com.homeservice.app.ui.state.UiState
import com.homeservice.app.ui.viewmodel.AuthViewModel

@Composable
fun LoginScreen(
    viewModel: AuthViewModel,
    onLoggedIn: (LoginResponse) -> Unit
) {
    var phone by remember { mutableStateOf("") }
    var otp by remember { mutableStateOf("") }

    val state by viewModel.userState.collectAsStateWithLifecycle()

    LaunchedEffect(state) {
        if (state is UiState.Success) {
            onLoggedIn((state as UiState.Success<LoginResponse>).data)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Home Service App", style = MaterialTheme.typography.headlineSmall)
        Text("Login with OTP", style = MaterialTheme.typography.bodyMedium)

        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            label = { Text("Mobile Number") }
        )

        OutlinedTextField(
            value = otp,
            onValueChange = { otp = it },
            label = { Text("OTP") }
        )

        Button(onClick = { viewModel.login(phone, otp) }) {
            Text("Continue")
        }

        when (state) {
            UiState.Loading -> PrimaryLoading()
            is UiState.Error -> Text((state as UiState.Error).message, color = MaterialTheme.colorScheme.error)
            else -> Unit
        }

        Text("Demo: OTP any 4+ digits | phone ending 11=Provider, 00=Admin")
    }
}
