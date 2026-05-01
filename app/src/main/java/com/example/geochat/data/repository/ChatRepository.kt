package com.example.geochat.data.repository

import com.example.geochat.data.Connection
import com.example.geochat.data.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class ChatRepository {

    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    fun listenConnections(
        onResult: (List<Connection>) -> Unit
    ) {

        val uid = auth.currentUser?.uid ?: return

        db.collection("connections")
            .addSnapshotListener { snapshot, _ ->

                val connections = mutableListOf<Connection>()

                snapshot?.documents?.forEach { doc ->

                    val userA = doc.getString("userA") ?: return@forEach
                    val userB = doc.getString("userB") ?: return@forEach

                    if (userA != uid && userB != uid) return@forEach

                    val otherUserId = if (userA == uid) userB else userA

                    // fetch other user data
                    db.collection("users")
                        .document(otherUserId)
                        .get()
                        .addOnSuccessListener { userDoc ->

                            val user = userDoc.toObject(User::class.java) ?: return@addOnSuccessListener

                            val connection = Connection(
                                id = doc.id,
                                user = user,
                                lastMessage = doc.getString("lastMessage") ?: "",
                                lastMessageTime = doc.getLong("lastMessageTime")?.toString() ?: "",
                                unreadCount = doc.getLong("unreadCount")?.toInt() ?: 0,
                                isPinned = doc.getBoolean("isPinned") ?: false
                            )

                            connections.add(connection)

                            onResult(connections)
                        }
                }
            }
    }
}