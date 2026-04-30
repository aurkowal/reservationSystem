package pl.coderslab.reservationsystem.service;

import org.springframework.stereotype.Service;
import pl.coderslab.reservationsystem.entity.Festival;
import pl.coderslab.reservationsystem.repository.FestivalRepository;

import java.util.List;

@Service
public class FestivalService {

    private final FestivalRepository festivalRepository;

    public FestivalService(FestivalRepository festivalRepository) {
        this.festivalRepository = festivalRepository;
    }

    public List<Festival> getAll() {
        return festivalRepository.findAll();
    }

    public Festival getById(Long id) {
        return festivalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Festival not found"));
    }

    public Festival save(Festival festival) {
        return festivalRepository.save(festival);
    }

    public void delete(Long id) {
        festivalRepository.deleteById(id);
    }

    public Festival update(Long id, Festival festival) {
        Festival festivalToUpdate = festivalRepository.findById(id).orElseThrow(() -> new RuntimeException("Festival not found"));
        festivalToUpdate.setDescription(festival.getDescription());
        festivalToUpdate.setLocation(festival.getLocation());
        return festivalRepository.save(festivalToUpdate);
    }
}