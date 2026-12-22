package com.example.demo.dto;


import com.fasterxml.jackson.annotation.JsonProperty;

public class ReservationResponse {

    @JsonProperty("seat_number")
    private String seatNumber;

    public ReservationResponse(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public String getSeatNumber() {
        return seatNumber;
    }
}
