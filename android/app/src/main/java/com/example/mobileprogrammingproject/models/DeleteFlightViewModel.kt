package com.example.mobileprogrammingproject.models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobileprogrammingproject.entities.Flight
import com.example.mobileprogrammingproject.repository.FlightRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DeleteFlightViewModel(
    private val repo: FlightRepository = FlightRepository()
) : ViewModel() {

    private val _flightList = MutableStateFlow<List<Flight>>(emptyList())
    val flightList = _flightList.asStateFlow()

    fun loadFlights() {
        viewModelScope.launch {
            _flightList.value = repo.getAllFlights()
        }
    }

    fun deleteFlight(id: Long) {
        viewModelScope.launch {
            repo.deleteFlight(id)
            loadFlights()
        }
    }
}
