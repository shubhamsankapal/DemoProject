package com.homeservice.backend.service;

import com.homeservice.backend.dto.BookingRequest;
import com.homeservice.backend.model.Booking;
import com.homeservice.backend.repository.BookingRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public Booking createBooking(BookingRequest request) {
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
        return bookingRepository.save(booking);
    }

    public List<Booking> getCustomerBookings(Long customerId) {
        return bookingRepository.findByCustomerId(customerId);
    }
}
