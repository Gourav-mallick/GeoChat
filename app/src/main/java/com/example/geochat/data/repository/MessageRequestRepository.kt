package com.example.geochat.data.repository



import com.example.geochat.data.MessageRequest
import com.example.geochat.data.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class MessageRequestRepository {

    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    fun listenRequests(
        onResult: (List<MessageRequest>) -> Unit
    ) {

        val uid = auth.currentUser?.uid ?: return

        db.collection("requests")
            .whereEqualTo("toUserId", uid)
            .whereEqualTo("status", "pending")
            .addSnapshotListener { snapshot, _ ->

                val list = snapshot?.documents?.mapNotNull { doc ->

                    MessageRequest(
                        user = User(
                            id = doc.getString("fromUserId") ?: "",
                            name = "",
                            username = ""
                        ),
                        requestMessage = doc.getString("requestMessage") ?: "",
                        requestTime = doc.getLong("timestamp")?.toString() ?: ""
                    )

                } ?: emptyList()

                onResult(list)
            }
    }
}