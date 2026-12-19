package com.ubaya.habittracker.model

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.ubaya.habittracker.util.DB_NAME

@Database(entities = [User::class, Habit::class], version = 1)
abstract class HabitDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun habitDao(): HabitDao

    companion object {
        @Volatile
        private var instance: HabitDatabase? = null
        private val LOCK = Any()


        private val seedCallback = object : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                db.execSQL(
                    "INSERT INTO user (username, password, logged_in) VALUES ('student', '123', 0)"
                )
            }
        }


        fun getInstance(context: Context): HabitDatabase {
            return instance ?: synchronized(LOCK) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    HabitDatabase::class.java,
                    DB_NAME
                ).addCallback(seedCallback).build().also { instance = it }
            }
        }
    }
}
