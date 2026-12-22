package com.example.mobileprogrammingproject.models

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobileprogrammingproject.api.RetrofitInstance
import com.example.mobileprogrammingproject.entities.Bus
import kotlinx.coroutines.launch

class BusResultsViewModel : ViewModel() {

    var expeditions by mutableStateOf<List<Bus>>(emptyList())
    var isLoading by mutableStateOf(false)
    var errorMessage by mutableStateOf<String?>(null)

    fun fetchBusResults(from: String, to: String, date: String) {
        viewModelScope.launch {
            try {
                isLoading = true
                val response = RetrofitInstance.api.searchBus(
                    from = from,
                    to = to,
                    date = date
                )
                expeditions = response
            } catch (e: Exception) {
                errorMessage = e.message
            } finally {
                isLoading = false
            }
        }
        Log.d("BUS_REQ", "API CALL: from=$from, to=$to, date=$date")

    }
}
