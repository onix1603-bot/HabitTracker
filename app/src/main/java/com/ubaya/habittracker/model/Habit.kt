package com.ubaya.habittracker.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

// Entity = tabel "habit" di SQLite.
// Semua field memakai "var" agar bisa diubah oleh Two Way Data Binding (halaman Edit Habit).
@Entity(tableName = "habit")
data class Habit(
    @ColumnInfo(name = "name")
    var name: String,
    @ColumnInfo(name = "description")
    var description: String,
    @ColumnInfo(name = "goal")
    var goal: Int,
    @ColumnInfo(name = "unit")
    var unit: String,
    @ColumnInfo(name = "icon_name")
    var iconName: String,
    @ColumnInfo(name = "progress")
    var progress: Int
) {
    @PrimaryKey(autoGenerate = true)
    var uuid: Int = 0

    // status dihitung dari progress, tidak disimpan di tabel
    fun isCompleted(): Boolean = progress >= goal
}
