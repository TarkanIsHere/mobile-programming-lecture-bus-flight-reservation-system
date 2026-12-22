package com.example.mobileprogrammingproject.entities


data class Reservation(
    val id: Long,
    val bus_id: Long,
    val seat_number: String,
    val is_reserved: Boolean,
    val user_id: Long,
    val date: String?,
    val created_at: String?
)
