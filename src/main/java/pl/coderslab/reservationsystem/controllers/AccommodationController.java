package pl.coderslab.reservationsystem.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import pl.coderslab.reservationsystem.entity.Accommodation;
import pl.coderslab.reservationsystem.service.AccommodationService;

import java.util.List;

@RestController
@RequestMapping("/accommodation")
public class AccommodationController {

    private final AccommodationService accommodationService;
    public AccommodationController(AccommodationService accommodationService) {
        this.accommodationService = accommodationService;
    }

    @GetMapping
    public List<Accommodation> getAllAccommodations() {
        return accommodationService.getAll();
    }

    @GetMapping("/festival/{festivalId}")
    public List<Accommodation> getByFestivalId(@PathVariable("id") Long id) {
        return accommodationService.getByFestival(id);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Accommodation createAccommodation(@RequestBody Accommodation accommodation) {
        return accommodationService.save(accommodation);
    }
}
