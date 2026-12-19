package com.ubaya.habittracker.view

import com.ubaya.habittracker.R


object HabitIcons {
    val names = listOf("Fitness", "Water", "Reading", "Health", "Sleep", "Walking")

    fun getResId(name: String): Int = when (name) {
        "Fitness" -> R.drawable.ic_fitness
        "Water" -> R.drawable.ic_water
        "Reading" -> R.drawable.ic_book
        "Sleep" -> R.drawable.ic_sleep
        "Walking" -> R.drawable.ic_walk
        else -> R.drawable.ic_health
    }
}
