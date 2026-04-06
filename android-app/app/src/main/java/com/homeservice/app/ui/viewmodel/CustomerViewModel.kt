package com.homeservice.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.homeservice.app.data.model.*
import com.homeservice.app.data.repo.HomeServiceRepository
import com.homeservice.app.ui.state.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class CustomerViewModel @Inject constructor(
    private val repository: HomeServiceRepository
) : ViewModel() {

    private val _services = MutableStateFlow<UiState<List<ServiceItem>>>(UiState.Loading)
    val services: StateFlow<UiState<List<ServiceItem>>> = _services.asStateFlow()

    private val _bookings = MutableStateFlow<UiState<List<Booking>>>(UiState.Loading)
    val bookings: StateFlow<UiState<List<Booking>>> = _bookings.asStateFlow()

    private val _actionMessage = MutableStateFlow<String?>(null)
    val actionMessage: StateFlow<String?> = _actionMessage.asStateFlow()

    fun loadServices() {
        viewModelScope.launch {
            _services.value = UiState.Loading
            _services.value = runCatching { repository.getServices() }
                .fold(onSuccess = { UiState.Success(it) }, onFailure = { UiState.Error(it.message ?: "Failed to load services") })
        }
    }

    fun loadBookings(customerId: Long) {
        viewModelScope.launch {
            _bookings.value = UiState.Loading
            _bookings.value = runCatching { repository.getCustomerBookings(customerId) }
                .fold(onSuccess = { UiState.Success(it) }, onFailure = { UiState.Error(it.message ?: "Failed to load bookings") })
        }
    }

    fun bookNow(customerId: Long, serviceId: Long, problem: String, paymentMethod: PaymentMethod) {
        viewModelScope.launch {
            runCatching {
                val address = repository.addAddress(
                    AddressRequest(customerId, "Home", "Pune, Maharashtra", 18.5204, 73.8567)
                )
                repository.createBooking(
                    BookingRequest(
                        customerId = customerId,
                        serviceId = serviceId,
                        addressId = address.id,
                        latitude = address.latitude,
                        longitude = address.longitude,
                        scheduleAt = "2026-04-08T10:30:00",
                        description = problem,
                        paymentMethod = paymentMethod
                    )
                )
            }.onSuccess {
                _actionMessage.value = "Booking created successfully (#${it.id})"
                loadBookings(customerId)
            }.onFailure {
                _actionMessage.value = it.message ?: "Booking failed"
            }
        }
    }

    fun submitReview(booking: Booking, rating: Int, comment: String) {
        viewModelScope.launch {
            val providerId = booking.providerId ?: return@launch
            runCatching {
                repository.submitReview(ReviewRequest(booking.id, booking.customerId, providerId, rating, comment))
            }.onSuccess {
                _actionMessage.value = "Review submitted"
            }.onFailure {
                _actionMessage.value = it.message ?: "Review failed"
            }
        }
    }

    fun consumeActionMessage() {
        _actionMessage.value = null
    }
}
