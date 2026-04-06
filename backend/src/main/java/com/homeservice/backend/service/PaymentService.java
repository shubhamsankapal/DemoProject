package com.homeservice.backend.service;

import com.homeservice.backend.dto.PaymentRequest;
import com.homeservice.backend.model.Booking;
import com.homeservice.backend.model.Payment;
import com.homeservice.backend.repository.BookingRepository;
import com.homeservice.backend.repository.PaymentRepository;
import java.time.LocalDateTime;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;

    public PaymentService(PaymentRepository paymentRepository, BookingRepository bookingRepository) {
        this.paymentRepository = paymentRepository;
        this.bookingRepository = bookingRepository;
    }

    public Payment createOrUpdate(PaymentRequest request) {
        Payment payment = paymentRepository.findByBookingId(request.bookingId()).orElse(new Payment());
        payment.setBookingId(request.bookingId());
        payment.setAmount(request.amount());
        payment.setMethod(request.method());
        payment.setStatus(Payment.PaymentStatus.SUCCESS);
        payment.setTransactionRef(request.transactionRef() != null ? request.transactionRef() : "demo-transaction");
        payment.setPaidAt(LocalDateTime.now());

        Booking booking = bookingRepository.findById(request.bookingId()).orElseThrow(() -> new IllegalArgumentException("Booking not found"));
        booking.setStatus(Booking.BookingStatus.COMPLETED);
        bookingRepository.save(booking);

        return paymentRepository.save(payment);
    }
}
