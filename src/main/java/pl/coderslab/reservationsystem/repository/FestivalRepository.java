package pl.coderslab.reservationsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.coderslab.reservationsystem.entity.Festival;

public interface FestivalRepository extends JpaRepository<Festival, Long> {
}
