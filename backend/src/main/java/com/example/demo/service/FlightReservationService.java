package com.example.demo.service;

import com.example.demo.entity.FlightReservation;
import com.example.demo.repository.FlightReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class FlightReservationService {

    @Autowired
    private FlightReservationRepository repo;

    public FlightReservation reserveSeat(Long flightId, String seat, Long userId, String date) {
        if (repo.existsByFlightIdAndSeatNumber(flightId, seat)) {
            throw new RuntimeException("Seat already reserved!");
        }

        FlightReservation r = new FlightReservation();
        r.setFlightId(flightId);
        r.setSeatNumber(seat);
        r.setUserId(userId);
        r.setDate(date);

        return repo.save(r);
    }

    public List<FlightReservation> getReservations(Long flightId) {
        return repo.findByFlightId(flightId);
    }

    public List<FlightReservation> getReservationsByUser(Long userId) {
        return repo.findByUserId(userId);
    }

    public void cancel(Long id) {
        repo.deleteById(id);
    }

    public List<FlightReservation> getByFlight(Long flightId) {
        return repo.findByFlightId(flightId);
    }

    public List<String> getReservedSeats(Long flightId, String date) {
        return repo.findReservedSeats(flightId, date);
    }

}
