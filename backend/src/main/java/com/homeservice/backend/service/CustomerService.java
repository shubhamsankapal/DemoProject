package com.homeservice.backend.service;

import com.homeservice.backend.dto.AddressRequest;
import com.homeservice.backend.dto.BookingRequest;
import com.homeservice.backend.model.Address;
import com.homeservice.backend.model.Booking;
import com.homeservice.backend.model.Payment;
import com.homeservice.backend.model.ProviderProfile;
import com.homeservice.backend.model.ServiceEntity;
import com.homeservice.backend.repository.AddressRepository;
import com.homeservice.backend.repository.BookingRepository;
import com.homeservice.backend.repository.PaymentRepository;
import com.homeservice.backend.repository.ProviderProfileRepository;
import com.homeservice.backend.repository.ServiceRepository;
import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {
    private final AddressRepository addressRepository;
    private final ServiceRepository serviceRepository;
    private final BookingRepository bookingRepository;
    private final ProviderProfileRepository providerProfileRepository;
    private final PaymentRepository paymentRepository;
    private final GeoService geoService;

    public CustomerService(
            AddressRepository addressRepository,
            ServiceRepository serviceRepository,
            BookingRepository bookingRepository,
            ProviderProfileRepository providerProfileRepository,
            PaymentRepository paymentRepository,
            GeoService geoService
    ) {
        this.addressRepository = addressRepository;
        this.serviceRepository = serviceRepository;
        this.bookingRepository = bookingRepository;
        this.providerProfileRepository = providerProfileRepository;
        this.paymentRepository = paymentRepository;
        this.geoService = geoService;
    }

    public Address addAddress(AddressRequest request) {
        Address address = new Address();
        address.setUserId(request.userId());
        address.setLabel(request.label());
        address.setFullAddress(request.fullAddress());
        address.setLatitude(request.latitude());
        address.setLongitude(request.longitude());
        return addressRepository.save(address);
    }

    public List<ServiceEntity> getServices() {
        return serviceRepository.findAll().stream().filter(ServiceEntity::getActive).toList();
    }

    public Booking createBooking(BookingRequest request) {
        ServiceEntity service = serviceRepository.findById(request.serviceId())
                .orElseThrow(() -> new IllegalArgumentException("Service not found"));

        Booking booking = new Booking();
        booking.setCustomerId(request.customerId());
        booking.setServiceId(request.serviceId());
        booking.setAddressId(request.addressId());
        booking.setLatitude(request.latitude());
        booking.setLongitude(request.longitude());
        booking.setScheduleAt(request.scheduleAt());
        booking.setDescription(request.description());
        booking.setImageUrl(request.imageUrl());
        booking.setStatus(Booking.BookingStatus.REQUESTED);
        booking.setFinalPrice(service.getBasePrice());

        providerProfileRepository.findByApproved(true).stream()
                .filter(p -> withinRadius(p, request.latitude(), request.longitude()))
                .max(Comparator.comparingDouble(ProviderProfile::getRating))
                .ifPresent(p -> booking.setProviderId(p.getUserId()));

        Booking savedBooking = bookingRepository.save(booking);

        Payment payment = new Payment();
        payment.setBookingId(savedBooking.getId());
        payment.setAmount(savedBooking.getFinalPrice());
        payment.setMethod(request.paymentMethod() != null ? request.paymentMethod() : Payment.PaymentMethod.COD);
        payment.setStatus(Payment.PaymentStatus.PENDING);
        paymentRepository.save(payment);

        return savedBooking;
    }

    private boolean withinRadius(ProviderProfile profile, double lat, double lon) {
        if (profile.getLatitude() == null || profile.getLongitude() == null) {
            return false;
        }
        return geoService.distanceKm(profile.getLatitude(), profile.getLongitude(), lat, lon) <= profile.getServiceRadiusKm();
    }

    public List<Booking> getBookings(Long customerId) {
        return bookingRepository.findByCustomerId(customerId);
    }

    public Booking cancelBooking(Long bookingId, Long customerId) {
        Booking booking = bookingRepository.findById(bookingId).orElseThrow(() -> new IllegalArgumentException("Booking not found"));
        if (!booking.getCustomerId().equals(customerId)) {
            throw new IllegalStateException("Booking does not belong to customer");
        }
        booking.setStatus(Booking.BookingStatus.CANCELLED);
        return bookingRepository.save(booking);
    }
}
