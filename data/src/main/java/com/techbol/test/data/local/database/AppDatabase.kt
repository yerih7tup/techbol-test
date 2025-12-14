package com.techbol.test.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.techbol.test.data.local.database.TaskItem
import com.techbol.test.data.local.database.TaskItemDao

@Database(entities = [UserEntity::class, TaskItem::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun taskItemDao(): TaskItemDao
}
