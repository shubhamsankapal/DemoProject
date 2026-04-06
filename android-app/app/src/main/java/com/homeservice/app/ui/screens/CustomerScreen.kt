package com.homeservice.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.homeservice.app.data.model.Booking
import com.homeservice.app.data.model.PaymentMethod
import com.homeservice.app.data.model.ServiceItem
import com.homeservice.app.ui.components.AppSection
import com.homeservice.app.ui.components.PrimaryLoading
import com.homeservice.app.ui.state.UiState
import com.homeservice.app.ui.viewmodel.CustomerViewModel

@Composable
fun CustomerScreen(viewModel: CustomerViewModel = hiltViewModel()) {
    val servicesState by viewModel.services.collectAsState()
    val bookingsState by viewModel.bookings.collectAsState()
    val actionMessage by viewModel.actionMessage.collectAsState()

    var problem by remember { mutableStateOf("Tap leakage in kitchen") }
    var selectedServiceId by remember { mutableStateOf<Long?>(null) }
    val customerId = 1001L

    LaunchedEffect(Unit) {
        viewModel.loadServices()
        viewModel.loadBookings(customerId)
    }

    LaunchedEffect(actionMessage) {
        actionMessage?.let { viewModel.consumeActionMessage() }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Customer Dashboard", style = MaterialTheme.typography.headlineSmall)

        actionMessage?.let {
            Text(it, color = MaterialTheme.colorScheme.primary)
        }

        AppSection(title = "Book Service", subtitle = "Select service, add issue and book") {
            ServiceSelector(servicesState, selectedServiceId) { selectedServiceId = it }

            OutlinedTextField(
                value = problem,
                onValueChange = { problem = it },
                label = { Text("Problem Description") },
                modifier = Modifier.fillMaxWidth()
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = {
                    selectedServiceId?.let { viewModel.bookNow(customerId, it, problem, PaymentMethod.ONLINE) }
                }) { Text("Book Online") }

                OutlinedButton(onClick = {
                    selectedServiceId?.let { viewModel.bookNow(customerId, it, problem, PaymentMethod.COD) }
                }) { Text("Book COD") }
            }
        }

        AppSection(title = "My Bookings") {
            when (bookingsState) {
                UiState.Loading -> PrimaryLoading()
                is UiState.Error -> Text((bookingsState as UiState.Error).message)
                is UiState.Success -> {
                    LazyColumn {
                        items((bookingsState as UiState.Success<List<Booking>>).data) { booking ->
                            BookingItem(booking = booking, onRate = { viewModel.submitReview(booking, 5, "Great service") })
                        }
                    }
                }
                UiState.Idle -> Unit
            }
        }
    }
}

@Composable
private fun ServiceSelector(
    servicesState: UiState<List<ServiceItem>>,
    selectedServiceId: Long?,
    onSelected: (Long) -> Unit
) {
    when (servicesState) {
        UiState.Loading -> PrimaryLoading()
        is UiState.Error -> Text(servicesState.message)
        is UiState.Success -> {
            LazyColumn(modifier = Modifier.height(160.dp)) {
                items(servicesState.data) { service ->
                    ElevatedCard(
                        onClick = { onSelected(service.id) },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(service.name)
                            Text("Starting ₹${service.basePrice}")
                            if (selectedServiceId == service.id) Text("Selected")
                        }
                    }
                }
            }
        }
        UiState.Idle -> Unit
    }
}

@Composable
private fun BookingItem(booking: Booking, onRate: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Column(modifier = Modifier.padding(10.dp)) {
            Text("Booking #${booking.id} | ${booking.status}")
            Text(booking.description)
            Text("Schedule: ${booking.scheduleAt}")
            if (booking.status.name == "COMPLETED") {
                TextButton(onClick = onRate) { Text("Rate & Review") }
            }
        }
    }
}
