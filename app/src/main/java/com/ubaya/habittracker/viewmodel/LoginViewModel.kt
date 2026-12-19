package com.ubaya.habittracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import com.ubaya.habittracker.util.buildDb
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext

class LoginViewModel(application: Application) : AndroidViewModel(application), CoroutineScope {
    private val job = Job()
    override val coroutineContext: CoroutineContext
        get() = job + Dispatchers.IO

    val sessionLD = MutableLiveData<Boolean>()
    val loginResultLD = MutableLiveData<Boolean>()

    fun checkSession() {
        launch {
            val db = buildDb(getApplication<Application>())
            sessionLD.postValue(db.userDao().selectLoggedIn() != null)
        }
    }

    fun login(username: String, password: String) {
        launch {
            val db = buildDb(getApplication<Application>())
            val user = db.userDao().login(username, password)
            if (user != null) {
                db.userDao().clearSession()
                db.userDao().setSession(user.uuid)
            }
            loginResultLD.postValue(user != null)
        }
    }
}
