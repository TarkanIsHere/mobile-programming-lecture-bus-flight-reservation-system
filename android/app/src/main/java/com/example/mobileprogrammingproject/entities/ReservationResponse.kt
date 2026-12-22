package com.example.mobileprogrammingproject.entities

import com.google.gson.annotations.SerializedName

data class ReservationResponse(
    @SerializedName("id")
    val id: Long,

    @SerializedName("bus_id")
    val busId: Long,

    @SerializedName("seat_number")
    val seatNumber: String,

    @SerializedName("is_reserved")
    val isReserved: Boolean,

    @SerializedName("user_id")
    val userId: Long,

    @SerializedName("date")
    val date: String
)
