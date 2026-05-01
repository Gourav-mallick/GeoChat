package com.example.geochat.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(

    @PrimaryKey
    val id: String = "",

    val name: String = "",
    val username: String = "",
    val avatar: String = "",
    val bio: String = "",
    val location: String = "",
    val isOnline: Boolean = false,
    val lastSeen: String = ""

)