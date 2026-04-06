package com.homeservice.app.data.repo

import com.homeservice.app.data.model.*
import com.homeservice.app.data.remote.ApiService
import kotlinx.coroutines.delay
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HomeServiceRepository @Inject constructor(
    private val apiService: ApiService
) {
    private val useMock = true

    suspend fun otpLogin(phone: String, otp: String): LoginResponse {
        if (!useMock) return apiService.otpLogin(LoginRequest(phone, otp, "User"))
        delay(350)
        val role = when {
            phone.endsWith("00") -> UserRole.ADMIN
            phone.endsWith("11") -> UserRole.PROVIDER
            else -> UserRole.CUSTOMER
        }
        return LoginResponse(
            userId = phone.takeLast(4).toLongOrNull() ?: 1001,
            token = "demo-token",
            role = role,
            name = "Demo User"
        )
    }

    suspend fun getServices(): List<ServiceItem> {
        if (!useMock) return apiService.getServices()
        delay(250)
        return listOf(
            ServiceItem(1, "Plumber", 299.0),
            ServiceItem(2, "Electrician", 399.0),
            ServiceItem(3, "AC Repair", 699.0),
            ServiceItem(4, "Cleaning", 499.0)
        )
    }

    suspend fun addAddress(address: AddressRequest): Address {
        if (!useMock) return apiService.addAddress(address)
        delay(200)
        return Address(1, address.userId, address.label, address.fullAddress, address.latitude, address.longitude)
    }

    suspend fun createBooking(request: BookingRequest): Booking {
        if (!useMock) return apiService.createBooking(request)
        delay(400)
        return Booking(
            id = System.currentTimeMillis(),
            customerId = request.customerId,
            providerId = 2001,
            serviceId = request.serviceId,
            addressId = request.addressId,
            description = request.description,
            status = BookingStatus.REQUESTED,
            finalPrice = 499.0,
            scheduleAt = request.scheduleAt
        )
    }

    suspend fun getCustomerBookings(customerId: Long): List<Booking> {
        if (!useMock) return apiService.getCustomerBookings(customerId)
        delay(200)
        return listOf(
            Booking(101, customerId, 2001, 1, 1, "Kitchen tap leaking", BookingStatus.ACCEPTED, 349.0, "2026-04-07T10:00:00"),
            Booking(102, customerId, null, 2, 1, "Fan not working", BookingStatus.REQUESTED, 399.0, "2026-04-08T14:00:00"),
            Booking(103, customerId, 2001, 4, 1, "Deep cleaning", BookingStatus.COMPLETED, 799.0, "2026-04-04T12:00:00")
        )
    }

    suspend fun getProviderRequests(providerId: Long): List<Booking> {
        if (!useMock) return apiService.getNearbyRequests(providerId, 18.5204, 73.8567)
        delay(300)
        return listOf(
            Booking(201, 3001, null, 1, 1, "Bathroom leakage", BookingStatus.REQUESTED, 399.0, "2026-04-07T09:00:00"),
            Booking(202, 3002, null, 3, 2, "AC cooling issue", BookingStatus.REQUESTED, 749.0, "2026-04-07T11:30:00")
        )
    }

    suspend fun updateBookingStatus(bookingId: Long, providerId: Long, status: BookingStatus): Booking {
        if (!useMock) return apiService.updateBookingStatus(bookingId, BookingActionRequest(providerId, status))
        delay(150)
        return Booking(bookingId, 3001, providerId, 1, 1, "Updated", status, 399.0, "2026-04-07T09:00:00")
    }

    suspend fun submitReview(review: ReviewRequest) {
        if (!useMock) apiService.submitReview(review)
    }

    suspend fun providerDashboard(providerId: Long): ProviderDashboard {
        delay(150)
        val requests = getProviderRequests(providerId)
        return ProviderDashboard(totalJobs = 42, pendingRequests = requests.size, todayEarning = 1850.0)
    }

    suspend fun adminDashboard(): AdminDashboard {
        delay(150)
        return AdminDashboard(totalUsers = 1240, pendingProviders = 17, activeServices = 24)
    }
}
