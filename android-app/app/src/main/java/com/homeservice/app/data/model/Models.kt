package com.homeservice.app.data.model

enum class UserRole { CUSTOMER, PROVIDER, ADMIN }

enum class BookingStatus { REQUESTED, ACCEPTED, ARRIVED, IN_PROGRESS, COMPLETED, CANCELLED, REJECTED }

enum class PaymentMethod { ONLINE, COD }

data class LoginRequest(
    val phone: String,
    val otp: String,
    val name: String,
    val role: UserRole? = null
)

data class LoginResponse(
    val userId: Long,
    val token: String,
    val role: UserRole,
    val name: String
)

data class ServiceItem(
    val id: Long,
    val name: String,
    val basePrice: Double,
    val active: Boolean = true
)

data class AddressRequest(
    val userId: Long,
    val label: String,
    val fullAddress: String,
    val latitude: Double,
    val longitude: Double
)

data class Address(
    val id: Long,
    val userId: Long,
    val label: String,
    val fullAddress: String,
    val latitude: Double,
    val longitude: Double
)

data class BookingRequest(
    val customerId: Long,
    val serviceId: Long,
    val addressId: Long,
    val latitude: Double,
    val longitude: Double,
    val scheduleAt: String,
    val description: String,
    val imageUrl: String? = null,
    val paymentMethod: PaymentMethod
)

data class Booking(
    val id: Long,
    val customerId: Long,
    val providerId: Long?,
    val serviceId: Long,
    val addressId: Long,
    val description: String,
    val status: BookingStatus,
    val finalPrice: Double? = null,
    val scheduleAt: String
)

data class ProviderRegistrationRequest(
    val userId: Long,
    val aadharNumber: String,
    val panNumber: String,
    val documentUrl: String,
    val latitude: Double,
    val longitude: Double
)

data class ProviderPricingRequest(
    val providerUserId: Long,
    val serviceId: Long,
    val price: Double
)

data class ProviderRequest(
    val bookingId: Long,
    val serviceName: String,
    val distanceKm: Double,
    val customerRating: Double
)

data class BookingActionRequest(
    val providerId: Long,
    val status: BookingStatus
)

data class PaymentRequest(
    val bookingId: Long,
    val amount: Double,
    val method: PaymentMethod,
    val transactionRef: String? = null
)

data class ReviewRequest(
    val bookingId: Long,
    val customerId: Long,
    val providerId: Long,
    val rating: Int,
    val comment: String
)


data class ProviderDashboard(
    val totalJobs: Int,
    val pendingRequests: Int,
    val todayEarning: Double
)

data class AdminDashboard(
    val totalUsers: Int,
    val pendingProviders: Int,
    val activeServices: Int
)
