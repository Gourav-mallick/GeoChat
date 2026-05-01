package com.example.geochat.utils


import kotlin.math.*

object GeoUtils {

    fun distanceKm(
        lat1: Double,
        lon1: Double,
        lat2: Double,
        lon2: Double
    ): Double {

        val R = 6371

        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)

        val a = sin(dLat/2) * sin(dLat/2) +
                cos(Math.toRadians(lat1)) *
                cos(Math.toRadians(lat2)) *
                sin(dLon/2) * sin(dLon/2)

        val c = 2 * atan2(sqrt(a), sqrt(1-a))

        return R * c
    }
}

fun parseLocation(location: String): Pair<Double, Double>? {

    val parts = location.split(",")

    if (parts.size != 2) return null

    val lat = parts[0].toDoubleOrNull()
    val lng = parts[1].toDoubleOrNull()

    return if (lat != null && lng != null) {
        Pair(lat, lng)
    } else null
}