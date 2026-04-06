package com.homeservice.backend.service;

import com.homeservice.backend.dto.ProviderPricingRequest;
import com.homeservice.backend.dto.ProviderRegistrationRequest;
import com.homeservice.backend.model.Booking;
import com.homeservice.backend.model.ProviderProfile;
import com.homeservice.backend.model.ProviderServicePricing;
import com.homeservice.backend.repository.BookingRepository;
import com.homeservice.backend.repository.ProviderProfileRepository;
import com.homeservice.backend.repository.ProviderServicePricingRepository;
import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProviderService {
    private final ProviderProfileRepository providerProfileRepository;
    private final ProviderServicePricingRepository pricingRepository;
    private final BookingRepository bookingRepository;
    private final GeoService geoService;

    public ProviderService(
            ProviderProfileRepository providerProfileRepository,
            ProviderServicePricingRepository pricingRepository,
            BookingRepository bookingRepository,
            GeoService geoService
    ) {
        this.providerProfileRepository = providerProfileRepository;
        this.pricingRepository = pricingRepository;
        this.bookingRepository = bookingRepository;
        this.geoService = geoService;
    }

    public ProviderProfile registerProvider(ProviderRegistrationRequest request) {
        ProviderProfile profile = providerProfileRepository.findByUserId(request.userId()).orElse(new ProviderProfile());
        profile.setUserId(request.userId());
        profile.setAadharNumber(request.aadharNumber());
        profile.setPanNumber(request.panNumber());
        profile.setDocumentUrl(request.documentUrl());
        profile.setLatitude(request.latitude());
        profile.setLongitude(request.longitude());
        profile.setApproved(false);
        return providerProfileRepository.save(profile);
    }

    public ProviderServicePricing upsertPricing(ProviderPricingRequest request) {
        ProviderServicePricing pricing = pricingRepository.findByProviderUserId(request.providerUserId()).stream()
                .filter(p -> p.getServiceId().equals(request.serviceId()))
                .findFirst()
                .orElse(new ProviderServicePricing());
        pricing.setProviderUserId(request.providerUserId());
        pricing.setServiceId(request.serviceId());
        pricing.setPrice(request.price());
        return pricingRepository.save(pricing);
    }

    public List<Booking> getNearbyOpenRequests(Long providerId, double providerLat, double providerLon) {
        ProviderProfile profile = providerProfileRepository.findByUserId(providerId)
                .orElseThrow(() -> new IllegalArgumentException("Provider profile not found"));

        if (!Boolean.TRUE.equals(profile.getApproved())) {
            throw new IllegalStateException("Provider not approved by admin yet");
        }

        return bookingRepository.findByStatus(Booking.BookingStatus.REQUESTED).stream()
                .filter(b -> geoService.distanceKm(providerLat, providerLon, b.getLatitude(), b.getLongitude()) <= profile.getServiceRadiusKm())
                .sorted(Comparator.comparingDouble(b -> geoService.distanceKm(providerLat, providerLon, b.getLatitude(), b.getLongitude())))
                .toList();
    }

    public Booking updateBookingStatus(Long bookingId, Long providerId, Booking.BookingStatus status) {
        Booking booking = bookingRepository.findById(bookingId).orElseThrow(() -> new IllegalArgumentException("Booking not found"));
        if (booking.getProviderId() == null) {
            booking.setProviderId(providerId);
        }
        if (!providerId.equals(booking.getProviderId())) {
            throw new IllegalStateException("Booking assigned to another provider");
        }
        booking.setStatus(status);
        return bookingRepository.save(booking);
    }

    public List<Booking> providerBookings(Long providerId) {
        return bookingRepository.findByProviderId(providerId);
    }
}
