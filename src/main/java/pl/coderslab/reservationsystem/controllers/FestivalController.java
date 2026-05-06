package pl.coderslab.reservationsystem.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import pl.coderslab.reservationsystem.entity.Festival;
import pl.coderslab.reservationsystem.service.FestivalService;

import java.util.List;

@RestController
@RequestMapping("/festivals")
public class FestivalController {

    private final FestivalService festivalService;

    public FestivalController(FestivalService festivalService) {
        this.festivalService = festivalService;
    }

    @GetMapping
    public List<Festival> getAllFestivals() {
        return festivalService.getAll();
    }

    @GetMapping("/{id}")
    public Festival getFestival(@PathVariable("id") Long id) {
        return festivalService.getById(id);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Festival createFestival(@RequestBody Festival festival) {
        return festivalService.save(festival);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Festival updateFestival(@PathVariable("id") Long id, @RequestBody Festival festival) {
        return festivalService.update(id, festival);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteFestival(@PathVariable("id") Long id) {
        festivalService.delete(id);
    }
}
