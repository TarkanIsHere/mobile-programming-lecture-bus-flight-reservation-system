package com.example.mobileprogrammingproject.entities


data class FlightReservation(
    val id: Long,
    val userId: Long,
    val flightId: Long,
    val seatNumber: String,
    val date: String
)
