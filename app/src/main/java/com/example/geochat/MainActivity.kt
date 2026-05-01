package com.example.geochat

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import com.example.geochat.data.repository.AuthRepository
import com.example.geochat.utils.LocationHelper
import com.google.android.gms.common.api.ResolvableApiException
import com.google.firebase.auth.FirebaseAuth
import com.google.android.gms.location.*

class MainActivity : ComponentActivity() {

    private lateinit var locationHelper: LocationHelper
    private val repo = AuthRepository()

    private val permissionLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { granted ->

            if (granted) {
                checkGpsEnabled()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        locationHelper = LocationHelper(this)

        checkPermission()

        setContent {
            GeoChatApp()
        }
    }

    private fun checkPermission() {

        val permission = Manifest.permission.ACCESS_FINE_LOCATION

        if (ContextCompat.checkSelfPermission(
                this,
                permission
            ) == PackageManager.PERMISSION_GRANTED
        ) {

            checkGpsEnabled()

        } else {

            permissionLauncher.launch(permission)

        }
    }

    private fun startLocationUpdates() {

        Log.d("LOCATION_FLOW", "startLocationUpdates called")

        locationHelper.startLocationUpdates { lat, lon ->

            val uid = FirebaseAuth.getInstance().currentUser?.uid
                ?: return@startLocationUpdates

            val location = "$lat,$lon"

            repo.updateLocation(uid, location)

            Log.d("LOCATION_FLOW", "Updated: $lat,$lon")
        }
    }


    private fun checkGpsEnabled() {

        val locationRequest = LocationRequest.Builder(
            Priority.PRIORITY_HIGH_ACCURACY,
            10000
        ).build()

        val builder = LocationSettingsRequest.Builder()
            .addLocationRequest(locationRequest)

        val client = LocationServices.getSettingsClient(this)

        val task = client.checkLocationSettings(builder.build())

        task.addOnSuccessListener {
            Log.d("GPS_CHECK","GPS already enabled")
            startLocationUpdates()
        }

        task.addOnFailureListener { exception ->

            if (exception is ResolvableApiException) {

                try {
                    exception.startResolutionForResult(
                        this,
                        1001
                    )
                } catch (e: Exception) {
                    e.printStackTrace()
                }

            }
        }
    }
}