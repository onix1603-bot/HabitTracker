package com.ubaya.habittracker.util

import android.content.Context
import com.ubaya.habittracker.model.HabitDatabase

const val DB_NAME = "habittrackerdb"

fun buildDb(context: Context): HabitDatabase {
    return HabitDatabase.getInstance(context)
}
