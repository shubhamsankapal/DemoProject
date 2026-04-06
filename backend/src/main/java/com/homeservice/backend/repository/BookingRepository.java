package com.homeservice.backend.repository;

import com.homeservice.backend.model.Booking;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByCustomerId(Long customerId);
    List<Booking> findByProviderId(Long providerId);
    List<Booking> findByStatus(Booking.BookingStatus status);
}
