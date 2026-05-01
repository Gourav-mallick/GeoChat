package com.example.geochat.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.geochat.data.local.dao.UserDao
import com.example.geochat.data.local.entity.UserEntity

@Database(
    entities = [UserEntity::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao

}