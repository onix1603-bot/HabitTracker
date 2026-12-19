package com.ubaya.habittracker.model

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken


class HabitStorage(context: Context) {
    private val prefs = context.applicationContext
        .getSharedPreferences("habit_prefs", Context.MODE_PRIVATE)
    private val gson = Gson()

    fun loadAll(): ArrayList<Habit> {
        val json = prefs.getString(KEY_HABITS, null) ?: return arrayListOf()
        val type = object : TypeToken<ArrayList<Habit>>() {}.type
        return gson.fromJson<ArrayList<Habit>>(json, type) ?: arrayListOf()
    }

    fun saveAll(list: List<Habit>) {
        prefs.edit().putString(KEY_HABITS, gson.toJson(list)).apply()
    }

    fun add(name: String, description: String, goal: Int, unit: String, iconName: String) {
        val list = loadAll()
        val nextId = (list.maxOfOrNull { it.id } ?: 0) + 1
        list.add(Habit(nextId, name, description, goal, unit, 0, iconName))
        saveAll(list)
    }

    companion object {
        private const val KEY_HABITS = "habits_json"
    }
}
