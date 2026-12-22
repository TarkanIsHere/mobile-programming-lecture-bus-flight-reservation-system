package com.example.mobileprogrammingproject.models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobileprogrammingproject.api.ApiService
import com.example.mobileprogrammingproject.api.RetrofitInstance
import com.example.mobileprogrammingproject.entities.SignUpRequest
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {

    fun signUp(
        email: String,
        username: String,
        password: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.api.signUp(
                    SignUpRequest(email, username, password)
                )

                if (response.isSuccessful) {
                    onSuccess()
                } else {
                    onError("Signup failed")
                }
            } catch (e: Exception) {
                onError(e.message ?: "Unknown error")
            }
        }
    }
}
