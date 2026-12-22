package com.example.mobileprogrammingproject.repository

import com.example.mobileprogrammingproject.api.RetrofitInstance
import com.example.mobileprogrammingproject.entities.AddFlightRequest
import com.example.mobileprogrammingproject.entities.Flight

class FlightRepository {

    private val api = RetrofitInstance.api

    suspend fun addFlight(req: AddFlightRequest): Boolean {
        val response = api.addFlight(req)
        return response.isSuccessful
    }


    suspend fun getAllFlights(): List<Flight> {
        return api.getAllFlights()
    }

    suspend fun deleteFlight(id: Long): Boolean {
        val response = api.deleteFlight(id)
        return response.isSuccessful
    }


}
