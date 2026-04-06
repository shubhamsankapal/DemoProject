package com.homeservice.app.data.remote

import com.homeservice.app.data.model.*
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    @POST("api/auth/otp-login")
    suspend fun otpLogin(@Body body: LoginRequest): LoginResponse

    @POST("api/customer/addresses")
    suspend fun addAddress(@Body body: AddressRequest): Address

    @GET("api/customer/services")
    suspend fun getServices(): List<ServiceItem>

    @POST("api/customer/bookings")
    suspend fun createBooking(@Body request: BookingRequest): Booking

    @GET("api/customer/bookings/{customerId}")
    suspend fun getCustomerBookings(@Path("customerId") customerId: Long): List<Booking>

    @PATCH("api/customer/bookings/{bookingId}/cancel")
    suspend fun cancelBooking(@Path("bookingId") bookingId: Long, @Query("customerId") customerId: Long): Booking

    @POST("api/provider/register")
    suspend fun registerProvider(@Body body: ProviderRegistrationRequest)

    @POST("api/provider/pricing")
    suspend fun setProviderPricing(@Body body: ProviderPricingRequest)

    @GET("api/provider/{providerId}/requests")
    suspend fun getNearbyRequests(
        @Path("providerId") providerId: Long,
        @Query("lat") lat: Double,
        @Query("lon") lon: Double
    ): List<Booking>

    @PATCH("api/provider/bookings/{bookingId}/status")
    suspend fun updateBookingStatus(@Path("bookingId") bookingId: Long, @Body request: BookingActionRequest): Booking

    @POST("api/payments")
    suspend fun pay(@Body body: PaymentRequest)

    @POST("api/reviews")
    suspend fun submitReview(@Body body: ReviewRequest)
}
