package com.homeservice.app.domain.usecase

import com.homeservice.app.data.repo.HomeServiceRepository
import javax.inject.Inject

class GetServicesUseCase @Inject constructor(
    private val repository: HomeServiceRepository
) {
    suspend operator fun invoke() = repository.getServices()
}
