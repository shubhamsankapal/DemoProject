package com.homeservice.app.domain.usecase

import com.homeservice.app.data.repo.HomeServiceRepository
import javax.inject.Inject

class AuthUseCase @Inject constructor(
    private val repository: HomeServiceRepository
) {
    suspend operator fun invoke(phone: String, otp: String) = repository.otpLogin(phone, otp)
}
