package com.example.splitsmart.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.splitsmart.data.repository.AuthRepository

class AuthViewModel : ViewModel() {

    private val repo = AuthRepository()

    val loginResult = MutableLiveData<Boolean>()
    val errorMessage = MutableLiveData<String>()

    fun login(email: String, password: String) {
        repo.login(email, password) { success, error ->
            if (success) {
                loginResult.postValue(true)
            } else {
                errorMessage.postValue(error ?: "Login failed")
            }
        }
    }

    fun register(email: String, password: String) {
        repo.register(email, password) { success, error ->
            if (success) {
                loginResult.postValue(true)
            } else {
                errorMessage.postValue(error ?: "Register failed")
            }
        }
    }
}