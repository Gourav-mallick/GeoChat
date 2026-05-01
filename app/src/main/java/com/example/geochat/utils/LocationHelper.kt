package com.example.geochat.utils


import android.annotation.SuppressLint
import android.content.Context
import android.location.Location
import android.util.Log
import com.google.android.gms.location.*


class LocationHelper(private val context: Context) {

    private val fusedClient =
        LocationServices.getFusedLocationProviderClient(context)

    private lateinit var locationCallback: LocationCallback

    private val locationRequest =
        LocationRequest.Builder(
            Priority.PRIORITY_HIGH_ACCURACY,
            10000
        )
            .setMinUpdateIntervalMillis(5000)
            .build()

    @SuppressLint("MissingPermission")
    fun startLocationUpdates(onLocation: (Double, Double) -> Unit) {

        Log.d("LOCATION_HELPER","Requesting current location")

        fusedClient.getCurrentLocation(
            Priority.PRIORITY_HIGH_ACCURACY,
            null
        ).addOnSuccessListener { location ->

            if (location != null) {

                Log.d("LOCATION_HELPER","Current location: ${location.latitude},${location.longitude}")

                onLocation(location.latitude, location.longitude)
            }
        }

        locationCallback = object : LocationCallback() {

            override fun onLocationResult(result: LocationResult) {

                val location = result.lastLocation ?: return

                Log.d("LOCATION_HELPER","New location: ${location.latitude},${location.longitude}")

                onLocation(location.latitude, location.longitude)
            }
        }

        fusedClient.requestLocationUpdates(
            locationRequest,
            locationCallback,
            context.mainLooper
        )
    }
}