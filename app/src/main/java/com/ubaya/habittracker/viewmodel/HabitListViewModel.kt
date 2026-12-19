package com.ubaya.habittracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import com.ubaya.habittracker.model.Habit
import com.ubaya.habittracker.model.HabitStorage

class HabitListViewModel(application: Application) : AndroidViewModel(application) {
    private val storage = HabitStorage(application)
    val habitsLD = MutableLiveData<ArrayList<Habit>>()

    fun refresh() {
        habitsLD.value = storage.loadAll()
    }

    fun changeProgress(habitId: Int, delta: Int) {
        val list = storage.loadAll()
        val habit = list.find { it.id == habitId } ?: return
        habit.progress = (habit.progress + delta).coerceIn(0, habit.goal)
        storage.saveAll(list)
        habitsLD.value = list
    }
}
