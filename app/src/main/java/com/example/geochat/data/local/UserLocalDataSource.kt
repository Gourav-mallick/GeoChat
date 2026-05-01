package com.example.geochat.data.local

import android.content.Context
import com.example.geochat.data.User
import com.example.geochat.data.mapper.toEntity

class UserLocalDataSource {

    suspend fun saveUser(context: Context, user: User) {

        val db = DatabaseProvider.getDatabase(context)
        val dao = db.userDao()

        dao.insertUser(user.toEntity())
    }
}