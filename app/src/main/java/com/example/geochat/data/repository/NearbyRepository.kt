package com.example.geochat.data.repository

import com.example.geochat.data.User
import com.example.geochat.utils.GeoUtils
import com.example.geochat.utils.parseLocation
import com.google.firebase.firestore.FirebaseFirestore

class NearbyRepository {

    fun getNearbyUsers(
        myLat: Double,
        myLng: Double,
        radiusKm: Int,
        onResult: (List<User>) -> Unit
    ) {

        FirebaseFirestore.getInstance()
            .collection("users")
            .get()
            .addOnSuccessListener { snapshot ->

                val users = snapshot.documents.mapNotNull {
                    it.toObject(User::class.java)
                }

                val nearbyUsers = users.mapNotNull { user ->

                    val locationPair = parseLocation(user.location)
                        ?: return@mapNotNull null

                    val distance = GeoUtils.distanceKm(
                        myLat,
                        myLng,
                        locationPair.first,
                        locationPair.second
                    )

                    if (distance <= radiusKm) {

                        user.copy(
                            distance = "%.2f km".format(distance)
                        )

                    } else null
                }

                onResult(nearbyUsers)
            }
    }
}