package com.homeservice.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.homeservice.app.data.model.Booking
import com.homeservice.app.data.model.ProviderDashboard
import com.homeservice.app.ui.components.AppSection
import com.homeservice.app.ui.components.PrimaryLoading
import com.homeservice.app.ui.state.UiState
import com.homeservice.app.ui.viewmodel.ProviderViewModel

@Composable
fun ProviderScreen(viewModel: ProviderViewModel = hiltViewModel()) {
    val requestsState by viewModel.requests.collectAsState()
    val dashboardState by viewModel.dashboard.collectAsState()
    val providerId = 2011L

    LaunchedEffect(Unit) { viewModel.loadRequests(providerId) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Provider Dashboard", style = MaterialTheme.typography.headlineSmall)

        AppSection(title = "Today's Summary") {
            when (dashboardState) {
                UiState.Loading -> PrimaryLoading()
                is UiState.Error -> Text((dashboardState as UiState.Error).message)
                is UiState.Success -> ProviderStats((dashboardState as UiState.Success<ProviderDashboard>).data)
                UiState.Idle -> Unit
            }
        }

        AppSection(title = "Nearby Requests") {
            when (requestsState) {
                UiState.Loading -> PrimaryLoading()
                is UiState.Error -> Text((requestsState as UiState.Error).message)
                is UiState.Success -> {
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        items((requestsState as UiState.Success<List<Booking>>).data) { request ->
                            ProviderBookingCard(
                                booking = request,
                                onAccept = { viewModel.acceptRequest(providerId, request.id) },
                                onComplete = { viewModel.markCompleted(providerId, request.id) }
                            )
                        }
                    }
                }
                UiState.Idle -> Unit
            }
        }
    }
}

@Composable
private fun ProviderStats(stats: ProviderDashboard) {
    Text("Total Jobs: ${stats.totalJobs}")
    Text("Pending Requests: ${stats.pendingRequests}")
    Text("Today's Earnings: ₹${stats.todayEarning}")
}

@Composable
private fun ProviderBookingCard(booking: Booking, onAccept: () -> Unit, onComplete: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text("Booking #${booking.id}")
            Text("Issue: ${booking.description}")
            Text("Status: ${booking.status}")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = onAccept) { Text("Accept") }
                OutlinedButton(onClick = onComplete) { Text("Complete") }
            }
        }
    }
}
