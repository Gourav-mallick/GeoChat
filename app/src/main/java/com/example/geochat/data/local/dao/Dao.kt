package com.example.geochat.data.local.dao


import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.geochat.data.local.entity.UserEntity

@Dao
interface UserDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)

    @Query("SELECT * FROM users WHERE id = :userId")
    suspend fun getUser(userId: String): UserEntity?

    @Query("DELETE FROM users")
    suspend fun clearUsers()

    @Query("UPDATE users SET location = :location WHERE id = :userId")
    suspend fun updateLocation(userId: String, location: String)
}