package com.ubaya.habittracker.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey



@Entity(tableName = "user")
data class User(
    @ColumnInfo(name = "username")
    var username: String,
    @ColumnInfo(name = "password")
    var password: String,
    @ColumnInfo(name = "logged_in")
    var loggedIn: Int
) {
    @PrimaryKey(autoGenerate = true)
    var uuid: Int = 0
}
