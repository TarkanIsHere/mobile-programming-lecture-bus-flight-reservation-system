package com.example.mobileprogrammingproject.models

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobileprogrammingproject.api.RetrofitInstance
import kotlinx.coroutines.launch

class BusSeatViewModel : ViewModel() {

    var reservedSeats by mutableStateOf<List<String>>(emptyList())
        private set

    fun loadReservedSeats(busId: Long, date: String) {
        viewModelScope.launch {
            try {
                reservedSeats =
                    RetrofitInstance.api.getReservedSeats(busId, date)
            } catch (e: Exception) {
                Log.e("SeatVM", "Error loading reserved seats", e)
            }
        }
    }
}
