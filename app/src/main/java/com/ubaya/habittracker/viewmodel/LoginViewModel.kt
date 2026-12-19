package com.ubaya.habittracker.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class LoginViewModel : ViewModel() {
    val loginResultLD = MutableLiveData<Boolean>()

    fun login(username: String, password: String) {
        loginResultLD.value = (username.trim() == USERNAME && password == PASSWORD)
    }

    companion object {
        private const val USERNAME = "student"
        private const val PASSWORD = "123"
    }
}
