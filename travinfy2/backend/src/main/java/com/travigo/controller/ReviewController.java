package com.travigo.controller;

import com.travigo.entity.Review;
import com.travigo.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@CrossOrigin(origins = "*")
public class ReviewController {

    @Autowired
    private ReviewRepository reviewRepository;

    @PostMapping
    public ResponseEntity<?> postReview(@RequestBody Review review) {
        return ResponseEntity.ok(reviewRepository.save(review));
    }

    @GetMapping("/agency/{agencyId}")
    public List<Review> getReviewsByAgency(@PathVariable Long agencyId) {
        return reviewRepository.findByAgencyId(agencyId);
    }
}
