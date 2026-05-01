package com.example.geochat.data.mapper


import com.example.geochat.data.User
import com.example.geochat.data.local.entity.UserEntity

fun User.toEntity(): UserEntity {

    return UserEntity(
        id = id,
        name = name,
        username = username,
        avatar = avatar,
        bio = bio,
        location = location,
        isOnline = isOnline,
        lastSeen = lastSeen
    )
}