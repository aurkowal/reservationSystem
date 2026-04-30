package pl.coderslab.reservationsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.coderslab.reservationsystem.entity.Accommodation;

import java.util.List;

public interface AccommodationRepository extends JpaRepository<Accommodation, Long> {
    List<Accommodation> findByFestivalId(Long festivalId);
}
