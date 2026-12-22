package com.example.mobileprogrammingproject.models

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobileprogrammingproject.api.RetrofitInstance
import com.example.mobileprogrammingproject.entities.FlightReservation
import com.example.mobileprogrammingproject.entities.FlightReservationRequest
import kotlinx.coroutines.launch
import kotlin.collections.map



class FlightReservationViewModel : ViewModel() {


    var myFlights = mutableStateOf<List<FlightReservation>>(emptyList())


    var reservedSeats = mutableStateOf<List<String>>(emptyList())




    fun loadUserFlights(userId: Long) {
        Log.d("FLIGHT_DEBUG", "Loading user flights for $userId")

        viewModelScope.launch {
            try {
                val list = RetrofitInstance.api.getUserFlights(userId)
                Log.d("FLIGHT_DEBUG", "Loaded flights: $list")

                myFlights.value = list
            } catch (e: Exception) {
                Log.e("FLIGHT_DEBUG", "User flight load error: ${e.message}")
            }
        }
    }



    fun loadFlightReservations(flightId: Long) {
        viewModelScope.launch {
            try {
                val res = RetrofitInstance.api.getFlightReservations(flightId)

                Log.d("FLIGHT_DEBUG", "Sunucudan gelen reservedSeats = $res")

                reservedSeats.value = res.map { it.seatNumber }

            } catch (e: Exception) {
                Log.e("FLIGHT_DEBUG", "Seat load error: ${e.message}")
            }
        }
    }


    fun reserveFlight(
        flightId: Long,
        seat: String,
        userId: Long,
        date: String,
        onSuccess: () -> Unit,
        onError: () -> Unit
    ) {
        viewModelScope.launch {
            try {
                val req = FlightReservationRequest(
                    flightId = flightId,
                    userId = userId,
                    seatNumber = seat,
                    date = date
                )

                val res = RetrofitInstance.api.reserveFlight(req)

                if (res.isSuccessful) {
                    // Kullanıcıya bildir
                    onSuccess()

                    // UI tarafında direkt ekliyoruz
                    reservedSeats.value = reservedSeats.value + seat

                } else {
                    onError()
                }

            } catch (e: Exception) {
                e.printStackTrace()
                onError()
            }
        }
    }


    fun cancelFlight(
        reservationId: Long,
        onSuccess: () -> Unit,
        onError: () -> Unit
    ) {
        viewModelScope.launch {
            try {
                val res = RetrofitInstance.api.cancelFlightReservation(reservationId)

                if (res.isSuccessful) {
                    onSuccess()
                    myFlights.value = myFlights.value.filter { it.id != reservationId }
                } else {
                    onError()
                }
            } catch (e: Exception) {
                onError()
            }
        }
    }
}
