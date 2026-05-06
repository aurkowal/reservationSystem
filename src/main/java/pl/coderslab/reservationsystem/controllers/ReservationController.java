package pl.coderslab.reservationsystem.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import pl.coderslab.reservationsystem.entity.Reservation;
import pl.coderslab.reservationsystem.service.ReservationService;

import java.util.List;

@RestController
@RequestMapping("/reservations")
@PreAuthorize("isAuthenticated()")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping("/user/{userId}")
    public List<Reservation> getUserReservations(@PathVariable("userId") Long id) {
        return reservationService.getUserReservations(id);
    }

    @PostMapping
    public Reservation createReservation(@RequestBody Reservation reservation) {
        return reservationService.create(reservation);
    }

    @PutMapping("/{id}/status")
    public Reservation updateStatus(@PathVariable("id") Long id, @RequestParam String status) {
        return reservationService.updateStatus(id, status);
    }

}
