package com.example.mobileprogrammingproject.models

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobileprogrammingproject.entities.AddBusRequest
import com.example.mobileprogrammingproject.repository.BusRepository
import kotlinx.coroutines.launch

class AddBusViewModel(
    private val repo: BusRepository = BusRepository()
) : ViewModel() {

    var addState by mutableStateOf(false)

    fun addBus(request: AddBusRequest) {
        viewModelScope.launch {
            addState = repo.addBus(request)
        }
    }
}
