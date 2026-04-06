package com.homeservice.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.homeservice.app.data.model.AdminDashboard
import com.homeservice.app.data.model.ServiceItem
import com.homeservice.app.data.repo.HomeServiceRepository
import com.homeservice.app.ui.state.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class AdminViewModel @Inject constructor(
    private val repository: HomeServiceRepository
) : ViewModel() {

    private val _services = MutableStateFlow<UiState<List<ServiceItem>>>(UiState.Loading)
    val services: StateFlow<UiState<List<ServiceItem>>> = _services.asStateFlow()

    private val _dashboard = MutableStateFlow<UiState<AdminDashboard>>(UiState.Loading)
    val dashboard: StateFlow<UiState<AdminDashboard>> = _dashboard.asStateFlow()

    fun loadServices() {
        viewModelScope.launch {
            _services.value = UiState.Loading
            _services.value = runCatching { repository.getServices() }
                .fold(onSuccess = { UiState.Success(it) }, onFailure = { UiState.Error(it.message ?: "Service load failed") })

            _dashboard.value = runCatching { repository.adminDashboard() }
                .fold(onSuccess = { UiState.Success(it) }, onFailure = { UiState.Error(it.message ?: "Dashboard load failed") })
        }
    }
}
