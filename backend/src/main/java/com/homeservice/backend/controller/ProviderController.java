package com.homeservice.backend.controller;

import com.homeservice.backend.dto.BookingActionRequest;
import com.homeservice.backend.dto.ProviderPricingRequest;
import com.homeservice.backend.dto.ProviderRegistrationRequest;
import com.homeservice.backend.model.Booking;
import com.homeservice.backend.model.ProviderProfile;
import com.homeservice.backend.model.ProviderServicePricing;
import com.homeservice.backend.service.ProviderService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/provider")
public class ProviderController {
    private final ProviderService providerService;

    public ProviderController(ProviderService providerService) {
        this.providerService = providerService;
    }

    @PostMapping("/register")
    public ProviderProfile register(@Valid @RequestBody ProviderRegistrationRequest request) {
        return providerService.registerProvider(request);
    }

    @PostMapping("/pricing")
    public ProviderServicePricing setPricing(@Valid @RequestBody ProviderPricingRequest request) {
        return providerService.upsertPricing(request);
    }

    @GetMapping("/{providerId}/requests")
    public List<Booking> nearbyRequests(
            @PathVariable Long providerId,
            @RequestParam Double lat,
            @RequestParam Double lon
    ) {
        return providerService.getNearbyOpenRequests(providerId, lat, lon);
    }

    @PatchMapping("/bookings/{bookingId}/status")
    public Booking updateStatus(@PathVariable Long bookingId, @Valid @RequestBody BookingActionRequest request) {
        return providerService.updateBookingStatus(bookingId, request.providerId(), request.status());
    }

    @GetMapping("/{providerId}/bookings")
    public List<Booking> providerBookings(@PathVariable Long providerId) {
        return providerService.providerBookings(providerId);
    }
}
