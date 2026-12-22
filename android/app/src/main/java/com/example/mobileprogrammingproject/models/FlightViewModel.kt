package com.example.mobileprogrammingproject.models

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobileprogrammingproject.entities.Flight
import com.example.mobileprogrammingproject.api.RetrofitInstance
import kotlinx.coroutines.launch

class FlightViewModel : ViewModel() {

    private val _flights = mutableStateOf<List<Flight>>(emptyList())
    val flights: State<List<Flight>> = _flights

    private val _isLoading = mutableStateOf(false)
    val isLoading: State<Boolean> = _isLoading

    private val _errorMessage = mutableStateOf<String?>(null)
    val errorMessage: State<String?> = _errorMessage

    fun loadFlights() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val result = RetrofitInstance.api.getFlights()
                _flights.value = result
            } catch (e: Exception) {
                _errorMessage.value = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun searchFlights(from: String, to: String, date: String) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val result = RetrofitInstance.api.searchFlight(from, to, date)
                _flights.value = result
            } catch (e: Exception) {
                _errorMessage.value = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }
}
