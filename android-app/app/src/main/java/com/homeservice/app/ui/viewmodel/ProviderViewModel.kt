package com.homeservice.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.homeservice.app.data.model.Booking
import com.homeservice.app.data.model.BookingStatus
import com.homeservice.app.data.model.ProviderDashboard
import com.homeservice.app.data.repo.HomeServiceRepository
import com.homeservice.app.ui.state.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class ProviderViewModel @Inject constructor(
    private val repository: HomeServiceRepository
) : ViewModel() {

    private val _requests = MutableStateFlow<UiState<List<Booking>>>(UiState.Loading)
    val requests: StateFlow<UiState<List<Booking>>> = _requests.asStateFlow()

    private val _dashboard = MutableStateFlow<UiState<ProviderDashboard>>(UiState.Loading)
    val dashboard: StateFlow<UiState<ProviderDashboard>> = _dashboard.asStateFlow()

    fun loadRequests(providerId: Long) {
        viewModelScope.launch {
            _requests.value = UiState.Loading
            _requests.value = runCatching { repository.getProviderRequests(providerId) }
                .fold(onSuccess = { UiState.Success(it) }, onFailure = { UiState.Error(it.message ?: "Unable to load requests") })
            _dashboard.value = runCatching { repository.providerDashboard(providerId) }
                .fold(onSuccess = { UiState.Success(it) }, onFailure = { UiState.Error(it.message ?: "Unable to load stats") })
        }
    }

    fun acceptRequest(providerId: Long, bookingId: Long) {
        update(providerId, bookingId, BookingStatus.ACCEPTED)
    }

    fun markCompleted(providerId: Long, bookingId: Long) {
        update(providerId, bookingId, BookingStatus.COMPLETED)
    }

    private fun update(providerId: Long, bookingId: Long, status: BookingStatus) {
        viewModelScope.launch {
            runCatching { repository.updateBookingStatus(bookingId, providerId, status) }
            loadRequests(providerId)
        }
    }
}
