package com.example.geochat.data.repository


import com.example.geochat.data.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class AuthRepository {

    private val auth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()

    fun registerUser(
        name: String,
        email: String,
        password: String,
        onResult: (Boolean, String?) -> Unit
    ) {

        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->

                if (task.isSuccessful) {

                    val uid = auth.currentUser!!.uid

                    val user = User(
                        id = uid,
                        name = name,
                        username = "",
                        avatar = "",
                        bio = "",
                        location = "",
                        isOnline = true,
                        lastSeen = ""
                    )

                    firestore.collection("users")
                        .document(uid)
                        .set(user)
                        .addOnSuccessListener {
                            onResult(true, null)
                        }
                        .addOnFailureListener {
                            onResult(false, it.message)
                        }

                } else {
                    onResult(false, task.exception?.message)
                }
            }
    }

    fun loginUser(
        email: String,
        password: String,
        onResult: (Boolean, String?) -> Unit
    ) {

        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->

                if (task.isSuccessful) {
                    onResult(true, null)
                } else {
                    onResult(false, task.exception?.message)
                }

            }
    }


    fun fetchUser(uid: String, onResult: (User?) -> Unit) {

        firestore.collection("users")
            .document(uid)
            .get()
            .addOnSuccessListener { document ->

                val user = document.toObject(User::class.java)
                onResult(user)

            }
            .addOnFailureListener {
                onResult(null)
            }
    }

    fun listenUser(uid: String, onResult: (User?) -> Unit) {

        firestore.collection("users")
            .document(uid)
            .addSnapshotListener { snapshot, _ ->

                val user = snapshot?.toObject(User::class.java)
                onResult(user)

            }

    }

    fun updateLocation(uid: String, location: String) {

        firestore.collection("users")
            .document(uid)
            .update("location", location)

    }

    fun updateUsername(uid: String, username: String) {

        firestore.collection("users")
            .document(uid)
            .update("username", username)
    }

    fun updateBio(uid: String, bio: String) {

        firestore.collection("users")
            .document(uid)
            .update("bio", bio)

    }


    fun checkUsernameAvailable(username: String, onResult: (Boolean) -> Unit) {

        FirebaseFirestore.getInstance()
            .collection("users")
            .whereEqualTo("username", username)
            .get()
            .addOnSuccessListener { result ->

                onResult(result.isEmpty) // true = available

            }
    }
}



