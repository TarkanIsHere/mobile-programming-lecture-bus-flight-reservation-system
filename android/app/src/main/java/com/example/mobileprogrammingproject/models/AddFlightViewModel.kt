package com.example.mobileprogrammingproject.models

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobileprogrammingproject.entities.AddFlightRequest
import com.example.mobileprogrammingproject.repository.FlightRepository
import kotlinx.coroutines.launch

class AddFlightViewModel(
    private val repo: FlightRepository = FlightRepository()
) : ViewModel() {

    var addState by mutableStateOf(false)

    fun addFlight(request: AddFlightRequest) {
        viewModelScope.launch {
            addState = repo.addFlight(request)
        }
    }
}
