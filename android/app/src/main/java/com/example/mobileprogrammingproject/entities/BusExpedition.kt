package com.example.mobileprogrammingproject.entities

data class BusExpedition(
    val id: Long?,
    val departure_city: String,
    val arrival_city: String,
    val company_name: String?,
    val capacity: Int?,
    val price: Int?,
    val trip_duration: String?,
    val seat_type: String?,
    val company_logo_url: String?,
    val date: String,
    val departure_time: String,
    val arrival_time: String
)
