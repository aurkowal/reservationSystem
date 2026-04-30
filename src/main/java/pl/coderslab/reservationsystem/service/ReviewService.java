package pl.coderslab.reservationsystem.service;

import org.springframework.stereotype.Service;
import pl.coderslab.reservationsystem.entity.Review;
import pl.coderslab.reservationsystem.repository.ReviewRepository;

import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;

    public ReviewService(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    public List<Review> getFestivalReviews(Long festivalId) {
        return reviewRepository.findByFestivalId(festivalId);
    }

    public List<Review> getAccommodationReviews(Long accommodationId) {
        return reviewRepository.findByAccommodationId(accommodationId);
    }

    public Review save(Review review) {
        return reviewRepository.save(review);
    }
}
