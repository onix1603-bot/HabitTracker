package com.ubaya.habittracker.view

import android.view.View
import com.ubaya.habittracker.model.Habit


interface HabitCardListener {
    fun onPlusClick(v: View, habit: Habit)
    fun onMinusClick(v: View, habit: Habit)
    fun onTitleClick(v: View, habit: Habit)
}


interface EditHabitListener {
    fun onSubmitClick(v: View)
}
