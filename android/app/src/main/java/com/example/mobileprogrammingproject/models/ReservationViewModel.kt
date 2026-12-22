package com.example.mobileprogrammingproject.models

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobileprogrammingproject.api.RetrofitInstance
import com.example.mobileprogrammingproject.entities.Reservation
import kotlinx.coroutines.launch

class ReservationViewModel : ViewModel() {

    var myReservations = mutableStateOf<List<Reservation>>(emptyList())

    fun loadReservations(userId: Long) {
        viewModelScope.launch {
            try {
                Log.d("RESERVATIONS", "Loading reservations for userId = $userId")

                val list = RetrofitInstance.api.getUserReservations(userId)
                myReservations.value = list

                Log.d("RESERVATIONS", "Loaded ${list.size} reservations")

            } catch (e: Exception) {
                Log.e("RESERVATIONS", "Error loading: ${e.message}")
            }
        }
    }

    fun cancelReservation(
        resId: Long,
        onSuccess: () -> Unit,
        onError: () -> Unit
    ) {
        viewModelScope.launch {
            try {
                Log.d("CANCEL", "Cancelling reservation id = $resId")

                val response = RetrofitInstance.api.cancelReservation(resId)

                if (response.isSuccessful) {
                    Log.d("CANCEL", "Success!")

                    // callback çalışsın
                    onSuccess()

                    // UI'daki listeyi güncelle
                    myReservations.value = myReservations.value.filter { it.id != resId }

                } else {
                    Log.e("CANCEL", "Backend error: ${response.code()}")
                    onError()
                }

            } catch (e: Exception) {
                Log.e("CANCEL", "Exception: ${e.message}")
                onError()
            }
        }
    }
}
