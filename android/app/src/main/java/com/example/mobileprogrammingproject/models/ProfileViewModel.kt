package com.example.mobileprogrammingproject.models


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobileprogrammingproject.api.RetrofitInstance
import com.example.mobileprogrammingproject.entities.ReservationResponse
import com.example.mobileprogrammingproject.utils.CurrentUser
import kotlinx.coroutines.launch
import androidx.compose.runtime.mutableStateOf

class ProfileViewModel : ViewModel() {

    var userReservations = mutableStateOf<List<ReservationResponse>>(emptyList())

    fun loadUserReservations() {
        val userId = CurrentUser.userId ?: return

        viewModelScope.launch {
            try {
                val result = RetrofitInstance.api.getReservationsByUser(userId)
                userReservations.value = result
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
