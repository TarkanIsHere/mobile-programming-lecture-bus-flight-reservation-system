package com.example.demo.service;

import com.example.demo.entity.Reservation;
import com.example.demo.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;


import com.example.demo.entity.Reservation;
import com.example.demo.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ReservationService {

    @Autowired
    private ReservationRepository reservationRepository;

    public List<Reservation> getReservations(Long busId) {
        return reservationRepository.findByBusId(busId);
    }

    public Reservation reserveSeat(Long busId, String seat, Long userId, LocalDate date) {

        if (reservationRepository.existsByBusIdAndSeatNumber(busId, seat)) {
            throw new RuntimeException("Seat already reserved");
        }

        Reservation r = new Reservation();
        r.setBusId(busId);
        r.setSeatNumber(seat);    //  seatNumber artık burada
        r.setReserved(true);
        r.setUserId(userId);
        r.setDate(date);

        return reservationRepository.save(r);
    }
    // ✔ Belirli kullanıcıya ait rezervasyonları getirir
    public List<Reservation> getReservationsByUser(Long userId) {
        return reservationRepository.findByUserId(userId);
    }

    public boolean cancelReservation(Long reservationId) {
        Optional<Reservation> r = reservationRepository.findById(reservationId);

        if (r.isPresent()) {
            reservationRepository.delete(r.get());
            return true;
        }

        return false;
    }

    public List<String> getReservedSeats(Long busId, LocalDate date) {
        return reservationRepository.findReservedSeats(busId, date);
    }




}
