package com.homeservice.backend.controller;

import com.homeservice.backend.dto.ReviewRequest;
import com.homeservice.backend.model.Review;
import com.homeservice.backend.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {
    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping
    public Review submit(@Valid @RequestBody ReviewRequest request) {
        return reviewService.addReview(request);
    }
}
