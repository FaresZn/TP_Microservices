package com.sesame.msreservationservice;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;
    private final StudentClient studentClient;

    // POST /reservations?studentId=1&yearUniv=2026-2027&startDate=...&endDate=...
    @PostMapping
    public Reservation createReservation(@RequestParam Long studentId,
                                         @RequestParam String yearUniv,
                                         @RequestParam String startDate,
                                         @RequestParam String endDate) {
        return reservationService.createReservation(
                studentId, yearUniv, LocalDate.parse(startDate), LocalDate.parse(endDate));
    }

    // GET /reservations : liste des réservations
    @GetMapping
    public List<Reservation> getAll() {
        return reservationService.getAll();
    }

    // GET /reservations/instance-test : quelle instance Student a répondu ?
    @GetMapping("/instance-test")
    public Map<String, String> instanceTest() {
        return studentClient.getInstance();
    }
}
