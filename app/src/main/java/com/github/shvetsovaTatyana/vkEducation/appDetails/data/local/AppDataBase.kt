package com.github.shvetsovaTatyana.vkEducation.appDetails.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [AppDetailsEntity::class], version = 2)
abstract class AppDatabase : RoomDatabase() {
    abstract fun appDetailsDao(): AppDetailsDao

    companion object {
        const val DATABASE_NAME = "app_database"
    }
}