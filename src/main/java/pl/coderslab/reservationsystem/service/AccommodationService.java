package pl.coderslab.reservationsystem.service;

import org.springframework.stereotype.Service;
import pl.coderslab.reservationsystem.entity.Accommodation;
import pl.coderslab.reservationsystem.repository.AccommodationRepository;

import java.util.List;

@Service
public class AccommodationService {

    private final AccommodationRepository accommodationRepository;

    public AccommodationService(AccommodationRepository accommodationRepository) {
        this.accommodationRepository = accommodationRepository;
    }

    public List<Accommodation> getAll() {
        return accommodationRepository.findAll();
    }

    public List<Accommodation> getByFestival(Long festivalId) {
        return accommodationRepository.findByFestivalId(festivalId);
    }

    public Accommodation save(Accommodation accommodation) {
        return accommodationRepository.save(accommodation);
    }
}