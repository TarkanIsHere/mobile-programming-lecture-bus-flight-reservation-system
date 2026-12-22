package com.example.demo.controller;

import com.example.demo.dto.FlightReservationRequest;
import com.example.demo.dto.FlightReservationResponse;
import com.example.demo.entity.FlightReservation;
import com.example.demo.service.FlightReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/flight-reservations")
@CrossOrigin("*")
public class FlightReservationController {

    @Autowired
    private FlightReservationService service;

    @PostMapping("/reserve")
    public ResponseEntity<?> reserve(@RequestBody FlightReservationRequest request) {
        try {
            FlightReservation r = service.reserveSeat(
                    request.getFlightId(),
                    request.getSeatNumber(),
                    request.getUserId(),
                    request.getDate()
            );
            return ResponseEntity.ok(r);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{flightId}")
    public List<FlightReservationResponse> getReservations(@PathVariable Long flightId) {
        return service.getReservations(flightId)
                .stream()
                .map(r -> new FlightReservationResponse(r.getId(), r.getSeatNumber()))
                .toList();
    }

    @GetMapping("/user/{userId}")
    public List<FlightReservation> getUserReservations(@PathVariable Long userId) {
        return service.getReservationsByUser(userId);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> cancel(@PathVariable Long id) {
        service.cancel(id);
        return ResponseEntity.ok("cancelled");
    }
    @GetMapping("/flight/{flightId}")
    public List<FlightReservation> getByFlight(@PathVariable Long flightId) {
        return service.getByFlight(flightId);
    }

    @GetMapping("/{flightId}/reserved-seats")
    public List<String> getReservedSeats(
            @PathVariable Long flightId,
            @RequestParam String date
    ) {
        return service.getReservedSeats(flightId, date);
    }


}
