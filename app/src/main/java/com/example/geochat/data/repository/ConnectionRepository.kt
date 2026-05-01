package com.example.geochat.data.repository


import com.google.firebase.firestore.FirebaseFirestore

class ConnectionRepository {

    private val db = FirebaseFirestore.getInstance()

    fun createConnection(
        userA: String,
        userB: String
    ) {

        // create deterministic id
        val id = if (userA < userB)
            "${userA}_${userB}"
        else
            "${userB}_${userA}"

        val data = hashMapOf(
            "id" to id,
            "userA" to userA,
            "userB" to userB,
            "createdAt" to System.currentTimeMillis(),
            "lastMessage" to "",
            "lastMessageTime" to 0,
            "unreadCount" to 0,
            "isPinned" to false
        )

        db.collection("connections")
            .document(id)
            .set(data)
    }
}