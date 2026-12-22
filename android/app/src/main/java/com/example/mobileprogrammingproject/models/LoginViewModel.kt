package com.example.mobileprogrammingproject.models

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobileprogrammingproject.repository.AuthRepository
import com.example.mobileprogrammingproject.utils.CurrentUser
import kotlinx.coroutines.launch

class LoginViewModel(
    private val repository: AuthRepository = AuthRepository()
) : ViewModel() {

    var loginState by mutableStateOf<LoginUIState>(LoginUIState.Idle)
        private set

    fun login(username: String, password: String) {
        viewModelScope.launch {
            loginState = LoginUIState.Loading

            val result = repository.login(username, password)

            if (result != null) {
                //  GİRİŞ YAPAN KULLANICIYI GLOBAL OLARAK SAKLA
                CurrentUser.userId = result.user_id
                CurrentUser.username = result.username

                loginState = LoginUIState.Success(result.admin)
            } else {
                loginState = LoginUIState.Error
            }
        }
    }
}

sealed class LoginUIState {
    object Idle : LoginUIState()
    object Loading : LoginUIState()
    data class Success(val admin: Boolean) : LoginUIState()
    object Error : LoginUIState()
}
