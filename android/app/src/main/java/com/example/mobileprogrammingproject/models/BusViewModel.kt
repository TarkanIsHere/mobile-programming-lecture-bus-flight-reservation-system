package com.example.mobileprogrammingproject.models

import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobileprogrammingproject.entities.Bus
import com.example.mobileprogrammingproject.api.RetrofitInstance
import kotlinx.coroutines.launch

class BusViewModel : ViewModel() {

    private val _busList = mutableStateOf<List<Bus>>(emptyList())
    val busList: State<List<Bus>> = _busList

    fun loadBusList() {
        viewModelScope.launch {
            try {
                val result = RetrofitInstance.api.getBusList()
                _busList.value = result
            } catch (e: Exception) {
                Log.e("BUS_API_ERROR", e.toString())
            }
        }
    }

    fun searchBus(from: String, to: String, date: String) {
        viewModelScope.launch {
            try {
                _busList.value = RetrofitInstance.api.searchBus(from, to, date)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
