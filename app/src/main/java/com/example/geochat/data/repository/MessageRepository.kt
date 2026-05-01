package com.example.geochat.data.repository


import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class MessageRepository {

    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    fun sendMessage(
        connectionId: String,
        text: String
    ) {

        val sender = auth.currentUser?.uid ?: return

        val id = db.collection("connections")
            .document(connectionId)
            .collection("messages")
            .document().id

        val data = hashMapOf(
            "id" to id,
            "senderId" to sender,
            "message" to text,
            "timestamp" to System.currentTimeMillis(),
            "type" to "text",
            "isRead" to false
        )

        val messageRef = db.collection("connections")
            .document(connectionId)
            .collection("messages")
            .document(id)

        messageRef.set(data)

        // update chat preview
        db.collection("connections")
            .document(connectionId)
            .update(
                mapOf(
                    "lastMessage" to text,
                    "lastMessageTime" to System.currentTimeMillis()
                )
            )
    }

    fun listenMessages(
        connectionId: String,
        onUpdate: (List<Map<String, Any>>) -> Unit
    ) {

        db.collection("connections")
            .document(connectionId)
            .collection("messages")
            .orderBy("timestamp")
            .addSnapshotListener { snap, _ ->

                if (snap != null) {

                    val messages = snap.documents.mapNotNull { it.data }

                    onUpdate(messages)
                }
            }
    }
}