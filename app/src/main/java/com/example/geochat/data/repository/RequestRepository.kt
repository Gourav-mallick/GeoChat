package com.example.geochat.data.repository


import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class RequestRepository {

    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    fun sendRequest(
        toUserId: String,
        message: String = "Hi! Let's connect"
    ) {

        val fromUserId = auth.currentUser?.uid ?: return

        val requestId = db.collection("requests").document().id

        val data = hashMapOf(
            "id" to requestId,
            "fromUserId" to fromUserId,
            "toUserId" to toUserId,
            "status" to "pending",
            "requestMessage" to message,
            "timestamp" to System.currentTimeMillis()
        )

        db.collection("requests")
            .document(requestId)
            .set(data)
    }

}