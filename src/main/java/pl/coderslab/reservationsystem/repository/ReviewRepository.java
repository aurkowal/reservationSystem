package pl.coderslab.reservationsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.coderslab.reservationsystem.entity.Review;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByFestivalId(Long festivalId);
    List<Review> findByAccommodationId(Long accommodationId);
}
