package com.ubaya.habittracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.ubaya.habittracker.model.HabitStorage

class NewHabitViewModel(application: Application) : AndroidViewModel(application) {
    private val storage = HabitStorage(application)

    fun addHabit(name: String, description: String, goal: Int, unit: String, iconName: String) {
        storage.add(name, description, goal, unit, iconName)
    }
}
