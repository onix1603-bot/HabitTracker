package com.ubaya.habittracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import com.ubaya.habittracker.model.Habit
import com.ubaya.habittracker.util.buildDb
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext

class HabitListViewModel(application: Application) : AndroidViewModel(application), CoroutineScope {
    private val job = Job()
    override val coroutineContext: CoroutineContext
        get() = job + Dispatchers.IO

    val habitsLD = MutableLiveData<List<Habit>>()

    fun refresh() {
        launch {
            val db = buildDb(getApplication<Application>())
            habitsLD.postValue(db.habitDao().selectAll())
        }
    }

    fun increase(habit: Habit) {
        launch {
            val db = buildDb(getApplication<Application>())
            db.habitDao().increase(habit.uuid)
            habitsLD.postValue(db.habitDao().selectAll())
        }
    }

    fun decrease(habit: Habit) {
        launch {
            val db = buildDb(getApplication<Application>())
            db.habitDao().decrease(habit.uuid)
            habitsLD.postValue(db.habitDao().selectAll())
        }
    }
}
