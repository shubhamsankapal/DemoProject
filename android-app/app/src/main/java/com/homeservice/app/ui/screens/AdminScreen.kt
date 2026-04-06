package com.homeservice.app.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.homeservice.app.data.model.AdminDashboard
import com.homeservice.app.data.model.ServiceItem
import com.homeservice.app.ui.components.AppSection
import com.homeservice.app.ui.components.PrimaryLoading
import com.homeservice.app.ui.state.UiState
import com.homeservice.app.ui.viewmodel.AdminViewModel

@Composable
fun AdminScreen(viewModel: AdminViewModel = hiltViewModel()) {
    val servicesState by viewModel.services.collectAsState()
    val dashboardState by viewModel.dashboard.collectAsState()

    LaunchedEffect(Unit) { viewModel.loadServices() }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Admin Dashboard", style = MaterialTheme.typography.headlineSmall)

        AppSection(title = "Platform Metrics") {
            when (dashboardState) {
                UiState.Loading -> PrimaryLoading()
                is UiState.Error -> Text((dashboardState as UiState.Error).message)
                is UiState.Success -> AdminStats((dashboardState as UiState.Success<AdminDashboard>).data)
                UiState.Idle -> Unit
            }
        }

        AppSection(title = "Managed Services") {
            when (servicesState) {
                UiState.Loading -> PrimaryLoading()
                is UiState.Error -> Text((servicesState as UiState.Error).message)
                is UiState.Success -> {
                    LazyColumn {
                        items((servicesState as UiState.Success<List<ServiceItem>>).data) { service ->
                            Text("• ${service.name} (₹${service.basePrice})")
                        }
                    }
                }
                UiState.Idle -> Unit
            }
        }
    }
}

@Composable
private fun AdminStats(stats: AdminDashboard) {
    Text("Total Users: ${stats.totalUsers}")
    Text("Pending Providers: ${stats.pendingProviders}")
    Text("Active Services: ${stats.activeServices}")
}
