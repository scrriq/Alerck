package com.example.alerck

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.alerck.account.db.UserDao
import com.example.alerck.account.db.UserEntity
import com.example.alerck.notification.db.NotificationDao
import com.example.alerck.notification.db.NotificationEntity
import com.example.alerck.tasks.db.TaskDao
import com.example.alerck.tasks.db.TaskEntity


@Database(
    entities = [TaskEntity::class, NotificationEntity::class, UserEntity::class],
    version = 4
)
abstract class AppDatabase : RoomDatabase() {


    abstract fun taskDao() : TaskDao
    abstract fun notificationDao(): NotificationDao
    abstract fun userDao(): UserDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDb(context: Context): AppDatabase = INSTANCE ?: synchronized(this) {
            Room.databaseBuilder(
                context,
                AppDatabase::class.java,
                "app-database"
            )
                .fallbackToDestructiveMigration() // удаляет старую БД при разработке
                .build()
                .also { INSTANCE = it }
        }
    }

}
