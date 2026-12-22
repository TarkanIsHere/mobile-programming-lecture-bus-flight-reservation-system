package com.example.demo.controller;

import com.example.demo.dto.AddBusRequest;
import com.example.demo.model.BusExpedition;
import com.example.demo.service.BusExpeditionService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/bus")
public class BusExpeditionController {

    private final BusExpeditionService service;

    public BusExpeditionController(BusExpeditionService service) {
        this.service = service;
    }

    @GetMapping
    public List<BusExpedition> getBusExpeditions() {
        return service.getAllBusExpeditions();
    }
    @GetMapping("/all")

    public List<BusExpedition> getAllBus() {
        return service.getAllBus();
    }


    @PostMapping("/add")
    public ResponseEntity<?> addBus(@RequestBody AddBusRequest req) {
        service.addBus(req);
        return ResponseEntity.ok("Bus trip added successfully");
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteBus(@PathVariable Long id) {
        service.deleteBus(id);
        return ResponseEntity.ok("Bus deleted");
    }



    @GetMapping("/search")
    public ResponseEntity<List<BusExpedition>> searchBus(
            @RequestParam String from,
            @RequestParam String to,
            @RequestParam String date
    ) {
        LocalDate parsedDate = LocalDate.parse(date.trim());
        return ResponseEntity.ok(service.searchBus(from, to, parsedDate));
    }



}
