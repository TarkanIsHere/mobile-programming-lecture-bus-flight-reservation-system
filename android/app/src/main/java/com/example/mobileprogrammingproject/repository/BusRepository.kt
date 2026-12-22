package com.example.mobileprogrammingproject.repository

import com.example.mobileprogrammingproject.api.RetrofitInstance
import com.example.mobileprogrammingproject.entities.AddBusRequest
import com.example.mobileprogrammingproject.entities.Bus

class BusRepository {

    private val api = RetrofitInstance.api

    suspend fun addBus(req: AddBusRequest): Boolean {
        val response = api.addBus(req)
        return response.isSuccessful
    }

    suspend fun getAllBus(): List<Bus> {
        return api.getAllBus()
    }

    suspend fun deleteBus(id: Long): Boolean {
        val response = api.deleteBus(id)
        return response.isSuccessful
    }
}
