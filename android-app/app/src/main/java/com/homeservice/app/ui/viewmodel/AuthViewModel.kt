package com.homeservice.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.homeservice.app.data.model.LoginResponse
import com.homeservice.app.data.repo.HomeServiceRepository
import com.homeservice.app.ui.state.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val repository: HomeServiceRepository
) : ViewModel() {

    private val _userState = MutableStateFlow<UiState<LoginResponse>>(UiState.Idle)
    val userState: StateFlow<UiState<LoginResponse>> = _userState.asStateFlow()

    fun login(phone: String, otp: String) {
        if (phone.length < 10) {
            _userState.value = UiState.Error("Please enter valid mobile number")
            return
        }
        if (otp.length < 4) {
            _userState.value = UiState.Error("Please enter valid OTP")
            return
        }

        viewModelScope.launch {
            _userState.value = UiState.Loading
            runCatching {
                repository.otpLogin(phone, otp)
            }.onSuccess {
                _userState.value = UiState.Success(it)
            }.onFailure {
                _userState.value = UiState.Error(it.message ?: "Login failed")
            }
        }
    }
}
