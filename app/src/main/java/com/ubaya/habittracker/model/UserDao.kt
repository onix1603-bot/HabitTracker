package com.ubaya.habittracker.model

import androidx.room.Dao
import androidx.room.Query

@Dao
interface UserDao {

    @Query("SELECT * FROM user WHERE username = :username AND password = :password LIMIT 1")
    fun login(username: String, password: String): User?


    @Query("SELECT * FROM user WHERE logged_in = 1 LIMIT 1")
    fun selectLoggedIn(): User?

    @Query("UPDATE user SET logged_in = 0")
    fun clearSession()

    @Query("UPDATE user SET logged_in = 1 WHERE uuid = :id")
    fun setSession(id: Int)
}
