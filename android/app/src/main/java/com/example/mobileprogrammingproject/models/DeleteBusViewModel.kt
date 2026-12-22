package com.example.mobileprogrammingproject.models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobileprogrammingproject.entities.Bus
import com.example.mobileprogrammingproject.repository.BusRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DeleteBusViewModel(
    private val repo: BusRepository = BusRepository()
) : ViewModel() {

    private val _busList = MutableStateFlow<List<Bus>>(emptyList())
    val busList = _busList.asStateFlow()

    fun loadBusList() {
        viewModelScope.launch {
            _busList.value = repo.getAllBus()
        }
    }

    fun deleteBus(id: Long) {
        viewModelScope.launch {
            repo.deleteBus(id)
            loadBusList()
        }
    }
}
