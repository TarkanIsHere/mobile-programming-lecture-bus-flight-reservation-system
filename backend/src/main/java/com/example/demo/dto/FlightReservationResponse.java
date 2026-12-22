package com.example.demo.dto;

public class FlightReservationResponse {
    private Long id;
    private String seatNumber;

    public FlightReservationResponse(Long id, String seatNumber) {
        this.id = id;
        this.seatNumber = seatNumber;
    }
}
