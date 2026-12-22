package com.example.demo.repository;

import com.example.demo.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface FlightRepository extends JpaRepository<Flight, Long> {


    @Query("SELECT f FROM Flight f WHERE " +
            "f.departure_city = :from AND " +
            "f.arrival_city = :to AND " +
            "f.date = :date")
    List<Flight> searchFlight(
            @Param("from") String from,
            @Param("to") String to,
            @Param("date") LocalDate date
    );





}
