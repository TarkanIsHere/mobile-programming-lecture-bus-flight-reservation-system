package com.example.mobileprogrammingproject.models


import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobileprogrammingproject.api.RetrofitInstance
import com.example.mobileprogrammingproject.entities.ReservationResponse
import com.example.mobileprogrammingproject.models.ReservationRequest
import kotlinx.coroutines.launch

class SeatSelectionViewModel : ViewModel() {

    var reservedSeats by mutableStateOf<List<String>>(emptyList())
        private set

    fun loadReservedSeats(busId: Long, date: String) {
        viewModelScope.launch {
            try {
                reservedSeats =
                    RetrofitInstance.api.getReservedSeats(busId, date)
                Log.e("SEAT_DEBUG", "FROM BACKEND = $reservedSeats")

            } catch (e: Exception) {
                Log.e("SeatVM", "Error loading reserved seats", e)
            }
        }
    }







    fun reserveSeat(
        busId: Long,
        seat: String,
        userId: Long,
        date: String,
        onSuccess: () -> Unit,
        onError: () -> Unit
    ) {
        viewModelScope.launch {
            try {
                RetrofitInstance.api.reserveSeat(
                    ReservationRequest(busId, seat, userId, date)
                )
                onSuccess()
            } catch (e: Exception) {
                onError()
            }
        }
    }
}
