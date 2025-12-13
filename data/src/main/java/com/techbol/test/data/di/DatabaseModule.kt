package com.techbol.test.data.di

import android.content.Context
import androidx.room.Room
import com.techbol.test.data.local.database.AppDatabase
import com.techbol.test.data.local.database.UserDao
import com.techbol.test.data.local.database.TaskItemDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "techbol-database"
        ).build()
    }

    @Provides
    fun provideUserDao(appDatabase: AppDatabase): UserDao {
        return appDatabase.userDao()
    }

    @Provides
    fun provideTaskItemDao(appDatabase: AppDatabase): TaskItemDao {
        return appDatabase.taskItemDao()
    }
}
