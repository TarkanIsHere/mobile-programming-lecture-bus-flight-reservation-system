package com.example.demo.repository;

import com.example.demo.entity.FlightReservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface FlightReservationRepository extends JpaRepository<FlightReservation, Long> {

    List<FlightReservation> findByFlightId(Long flightId);

    List<FlightReservation> findByUserId(Long userId);

    boolean existsByFlightIdAndSeatNumber(Long flightId, String seatNumber);


    @Query("""
        SELECT fr.seatNumber
        FROM FlightReservation fr
        WHERE fr.flightId = :flightId
          AND fr.date = :date
    """)
    List<String> findReservedSeats(
            @Param("flightId") Long flightId,
            @Param("date") String date
    );


}
