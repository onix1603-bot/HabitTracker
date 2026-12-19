package com.ubaya.habittracker.model

data class Habit(
    val id: Int,
    val name: String,
    val description: String,
    val goal: Int,
    val unit: String,
    var progress: Int = 0,
    val iconName: String
) {
    // status dihitung dari progress, bukan disimpan (agar selalu sinkron)
    fun isCompleted(): Boolean = progress >= goal
}
