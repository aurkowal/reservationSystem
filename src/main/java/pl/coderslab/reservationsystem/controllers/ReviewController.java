package pl.coderslab.reservationsystem.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import pl.coderslab.reservationsystem.entity.Review;
import pl.coderslab.reservationsystem.repository.ReviewRepository;
import pl.coderslab.reservationsystem.service.ReviewService;

import java.util.List;

@RestController
@RequestMapping("/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @GetMapping("/festival/{festivalId}")
    public List<Review> getFestivalReviews(@PathVariable("festivalId") Long id) {
        return reviewService.getFestivalReviews(id);
    }

    @GetMapping("/accommodation/{accommodationId}")
    public List<Review> getAccommodationReview(@PathVariable("accommodationId") Long id) {
        return reviewService.getAccommodationReviews(id);
    }


    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public Review createReview(@RequestBody Review review) {
        return reviewService.save(review);
    }
}
