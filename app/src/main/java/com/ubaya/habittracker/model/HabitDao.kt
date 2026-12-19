package com.ubaya.habittracker.model

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface HabitDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertAll(vararg habit: Habit)

    @Query("SELECT * FROM habit ORDER BY uuid ASC")
    fun selectAll(): List<Habit>

    @Query("SELECT * FROM habit WHERE uuid = :id")
    fun select(id: Int): Habit?


    @Update
    fun update(habit: Habit)


    @Query("UPDATE habit SET progress = MIN(goal, progress + 1) WHERE uuid = :id")
    fun increase(id: Int)


    @Query("UPDATE habit SET progress = MAX(0, progress - 1) WHERE uuid = :id")
    fun decrease(id: Int)
}
