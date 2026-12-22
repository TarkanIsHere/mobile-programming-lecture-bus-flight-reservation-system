package com.example.mobileprogrammingproject.models

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobileprogrammingproject.api.RetrofitInstance
import com.example.mobileprogrammingproject.entities.FlightReservationRequest
import com.example.mobileprogrammingproject.entities.FlightReservationRequestF
import kotlinx.coroutines.launch

class FlightSeatViewModel : ViewModel() {

    var reservedSeats by mutableStateOf<List<String>>(emptyList())
        private set

    fun loadReservedSeatsF(flightId: Long, date: String) {
        viewModelScope.launch {
            try {
                val result =
                    RetrofitInstance.api.getReservedSeatsF(flightId, date)

                Log.e("FLIGHT_VM", "FROM BACKEND = $result")
                reservedSeats = result

            } catch (e: Exception) {
                Log.e("FLIGHT_VM", "ERROR", e)
            }
        }
    }

    fun reserveSeat(
        flightId: Long,
        seat: String,
        userId: Long,
        date: String,
        onSuccess: () -> Unit,
        onError: () -> Unit
    ) {
        viewModelScope.launch {
            try {
                RetrofitInstance.api.reserveSeat(
                    FlightReservationRequestF(
                        flightId = flightId,
                        seatNumber = seat,
                        userId = userId,
                        date = date
                    )
                )
                onSuccess()
            } catch (e: Exception) {
                onError()
            }
        }
    }
}
