package com.homeservice.backend.service;

import com.homeservice.backend.dto.ReviewRequest;
import com.homeservice.backend.model.ProviderProfile;
import com.homeservice.backend.model.Review;
import com.homeservice.backend.repository.ProviderProfileRepository;
import com.homeservice.backend.repository.ReviewRepository;
import java.time.LocalDateTime;
import org.springframework.stereotype.Service;

@Service
public class ReviewService {
    private final ReviewRepository reviewRepository;
    private final ProviderProfileRepository providerProfileRepository;

    public ReviewService(ReviewRepository reviewRepository, ProviderProfileRepository providerProfileRepository) {
        this.reviewRepository = reviewRepository;
        this.providerProfileRepository = providerProfileRepository;
    }

    public Review addReview(ReviewRequest request) {
        Review review = new Review();
        review.setBookingId(request.bookingId());
        review.setCustomerId(request.customerId());
        review.setProviderId(request.providerId());
        review.setRating(request.rating());
        review.setComment(request.comment());
        review.setCreatedAt(LocalDateTime.now());
        Review saved = reviewRepository.save(review);

        ProviderProfile profile = providerProfileRepository.findByUserId(request.providerId())
                .orElseThrow(() -> new IllegalArgumentException("Provider profile not found"));
        int oldCount = profile.getTotalRatings();
        double oldAverage = profile.getRating();
        double newAverage = ((oldAverage * oldCount) + request.rating()) / (oldCount + 1);
        profile.setRating(newAverage);
        profile.setTotalRatings(oldCount + 1);
        providerProfileRepository.save(profile);

        return saved;
    }
}
