package com.example.demo.repository;

import com.example.demo.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByBusId(Long busId);

    boolean existsByBusIdAndSeatNumber(Long busId, String seatNumber);

    List<Reservation> findByUserId(Long userId);

    @Query("""
        SELECT r.seatNumber
        FROM Reservation r
        WHERE r.busId = :busId
          AND r.date = :date
          AND r.reserved = true
    """)
    List<String> findReservedSeats(
            @Param("busId") Long busId,
            @Param("date") LocalDate date
    );

}
