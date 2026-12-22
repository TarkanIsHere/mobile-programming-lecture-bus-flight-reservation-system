package com.example.mobileprogrammingproject.models

data class ReservationRequest(
    val busId: Long,
    val seatNumber: String,
    val userId: Long,
    val date: String
)
