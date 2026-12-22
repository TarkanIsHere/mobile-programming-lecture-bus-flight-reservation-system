package com.example.mobileprogrammingproject.entities

data class FlightReservationRequestF(
    val flightId: Long,
    val seatNumber: String,
    val userId: Long,
    val date: String
)
