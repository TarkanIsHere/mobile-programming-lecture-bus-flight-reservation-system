package com.example.demo.controller;

import com.example.demo.dto.AddFlightRequest;
import com.example.demo.model.Flight;
import com.example.demo.service.FlightService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/flights")
public class FlightController {

    private final FlightService flightService;

    public FlightController(FlightService flightService) {
        this.flightService = flightService;
    }

    @GetMapping
    public List<Flight> getFlights() {
        return flightService.getAllFlights();
    }

    @PostMapping("/add")
    public ResponseEntity<?> addFlight(@RequestBody AddFlightRequest req) {

        flightService.addFlight(req);
        return ResponseEntity.ok().body("Flight added successfully");
    }

    @GetMapping("/all")
    public List<Flight> getAllFlights() {
        return flightService.getAllFlights();
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteFlight(@PathVariable Long id) {
        flightService.deleteFlight(id);
        return ResponseEntity.ok("Flight deleted");
    }

    @GetMapping("/search")
    public ResponseEntity<List<Flight>> searchFlight(
            @RequestParam String from,
            @RequestParam String to,
            @RequestParam String date
    ) {
        LocalDate parsedDate = LocalDate.parse(date.trim());
        return ResponseEntity.ok(flightService.searchFlight(from, to, parsedDate));
    }

}
