package com.homeservice.backend.controller;

import com.homeservice.backend.dto.AddressRequest;
import com.homeservice.backend.dto.BookingRequest;
import com.homeservice.backend.model.Address;
import com.homeservice.backend.model.Booking;
import com.homeservice.backend.model.ServiceEntity;
import com.homeservice.backend.service.CustomerService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/addresses")
    public Address addAddress(@Valid @RequestBody AddressRequest request) {
        return customerService.addAddress(request);
    }

    @GetMapping("/services")
    public List<ServiceEntity> getServices() {
        return customerService.getServices();
    }

    @PostMapping("/bookings")
    public Booking createBooking(@Valid @RequestBody BookingRequest request) {
        return customerService.createBooking(request);
    }

    @GetMapping("/bookings/{customerId}")
    public List<Booking> getBookings(@PathVariable Long customerId) {
        return customerService.getBookings(customerId);
    }

    @PatchMapping("/bookings/{bookingId}/cancel")
    public Booking cancelBooking(@PathVariable Long bookingId, @RequestParam Long customerId) {
        return customerService.cancelBooking(bookingId, customerId);
    }
}
