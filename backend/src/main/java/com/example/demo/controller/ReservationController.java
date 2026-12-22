package com.example.demo.controller;

import com.example.demo.dto.ReservationRequest;
import com.example.demo.dto.ReservationResponse;
import com.example.demo.entity.Reservation;
import com.example.demo.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@CrossOrigin("*")
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    /*
    @GetMapping("/{busId}")
    public List<Reservation> getReservations(@PathVariable Long busId) {
        return reservationService.getReservations(busId);
    }*/

    @PostMapping("/reserve")
    public ResponseEntity<?> reserve(@RequestBody ReservationRequest request) {
        try {
            Reservation r = reservationService.reserveSeat(
                    request.getBusId(),
                    request.getSeatNumber(),
                    request.getUserId(),
                    request.getDate()
            );
            return ResponseEntity.ok(r);
        } catch (Exception e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    @GetMapping("/{busId}")
    public List<ReservationResponse> getReservations(@PathVariable Long busId) {
        return reservationService.getReservations(busId)
                .stream()
                .map(r -> new ReservationResponse(r.getSeat_number()))
                .toList();
    }

    @GetMapping("/user/{userId}")
    public List<Reservation> getReservationsByUser(@PathVariable Long userId) {
        return reservationService.getReservationsByUser(userId);
    }

    @DeleteMapping("/cancel/{reservationId}")
    public ResponseEntity<?> cancelReservation(@PathVariable Long reservationId) {
        boolean result = reservationService.cancelReservation(reservationId);

        if (result) {
            return ResponseEntity.ok("Reservation cancelled");
        } else {
            return ResponseEntity.status(404).body("Reservation not found");
        }
    }

    @GetMapping("/reservations/{busId}")
    public List<String> getReservedSeats(
            @PathVariable Long busId,
            @RequestParam String date
    ) {
        return reservationService.getReservedSeats(
                busId,
                LocalDate.parse(date)
        );
    }


}
