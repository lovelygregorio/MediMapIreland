package com.example.medimapireland.activities

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.medimapireland.R
import com.example.medimapireland.databinding.ActivityFacilitiesMapBinding
import com.example.medimapireland.main.MainApp
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.LatLngBounds
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.gms.tasks.CancellationTokenSource
import com.example.medimapireland.adapters.FacilityInfoWindowAdapter

class FacilitiesMapActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var binding: ActivityFacilitiesMapBinding
    private lateinit var app: MainApp
    private lateinit var map: GoogleMap

    // Request location permissions from the user
    private val locationPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val fineLocation =
            permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true

        val coarseLocation =
            permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true

        if (fineLocation || coarseLocation) {
            showCurrentLocation()
        } else {
            Toast.makeText(
                this,
                "Location permission denied",
                Toast.LENGTH_SHORT
            ).show()
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        // Initialise View Binding
        binding = ActivityFacilitiesMapBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Handle Up navigation to return to the previous screen
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        // Access the shared healthcare facility store
        app = application as MainApp

        // Disable the location button until the map is ready
        binding.btnCurrentLocation.isEnabled = false

        // Initialise the Google Maps fragment
        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.facilitiesMap) as SupportMapFragment

        mapFragment.getMapAsync(this)

        // Handle the current location button
        binding.btnCurrentLocation.setOnClickListener {
            showCurrentLocation()
        }
    }


    override fun onMapReady(googleMap: GoogleMap) {
        // Store the Google Maps instance
        map = googleMap

        // Enable map zoom controls
        map.uiSettings.isZoomControlsEnabled = true

        // Set the custom facility information window
        map.setInfoWindowAdapter(FacilityInfoWindowAdapter(this))

        // Display saved healthcare facilities
        displayFacilities()

        // Enable the current location button
        binding.btnCurrentLocation.isEnabled = true
    }

    private fun displayFacilities() {

        // Remove existing markers
        map.clear()

        // Retrieve facilities with selected locations
        val facilities = app.facilities.findAll().filter {
            it.lat != 53.3498 || it.lng != -6.2603
        }

        // Display the number of facilities on the map
        binding.tvFacilityCount.text = if (facilities.size == 1) {
            "1 healthcare facility displayed"
        } else {
            "${facilities.size} healthcare facilities displayed"
        }

        // Set the default camera position to Ireland
        val ireland = LatLng(53.4129, -8.2439)

        // Display Ireland if no facility locations are available
        if (facilities.isEmpty()) {
            map.moveCamera(
                CameraUpdateFactory.newLatLngZoom(ireland, 6f)
            )
            return
        }

        // Create bounds to include all facility markers
        val boundsBuilder = LatLngBounds.Builder()

        // Add a marker for each saved healthcare facility
        facilities.forEach { facility ->

            val location = LatLng(facility.lat, facility.lng)

            val marker = map.addMarker(
                MarkerOptions()
                    .position(location)
                    .title(facility.name)
                    .snippet("${facility.facilityType} | ${facility.county}")
            )

// Associate the healthcare facility with its marker
            marker?.tag = facility

            // Include the facility location in the map boundaries
            boundsBuilder.include(location)
        }

        // Zoom directly to the facility if only one exists
        if (facilities.size == 1) {

            val facility = facilities.first()

            map.moveCamera(
                CameraUpdateFactory.newLatLngZoom(
                    LatLng(facility.lat, facility.lng),
                    12f
                )
            )

        } else {

            // Adjust the camera to display all facility markers
            map.setOnMapLoadedCallback {
                map.animateCamera(
                    CameraUpdateFactory.newLatLngBounds(
                        boundsBuilder.build(),
                        100
                    )
                )
            }
        }
    }

    // Display the user's current location on the map
    private fun showCurrentLocation() {

        // Ensure the map has finished initialising
        if (!::map.isInitialized) return

        // Check precise location permission
        val fineLocation = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        // Check approximate location permission
        val coarseLocation = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        // Request permission if location access has not been granted
        if (!fineLocation && !coarseLocation) {
            locationPermissionLauncher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
            return
        }

        try {

            // Display the blue location dot on the map
            map.isMyLocationEnabled = true

            // Initialise the location provider
            val locationClient = LocationServices
                .getFusedLocationProviderClient(this)

            // Select accuracy based on the granted permission
            val priority = if (fineLocation) {
                Priority.PRIORITY_HIGH_ACCURACY
            } else {
                Priority.PRIORITY_BALANCED_POWER_ACCURACY
            }

            // Retrieve the user's current location
            locationClient.getCurrentLocation(
                priority,
                CancellationTokenSource().token
            ).addOnSuccessListener(this) { location ->

                if (location != null) {
                    val currentLocation = LatLng(
                        location.latitude,
                        location.longitude
                    )

                    // Move the camera to the user's location
                    map.animateCamera(
                        CameraUpdateFactory.newLatLngZoom(
                            currentLocation,
                            15f
                        )
                    )
                } else {
                    Toast.makeText(
                        this,
                        "Current location unavailable",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }.addOnFailureListener(this) {
                Toast.makeText(
                    this,
                    "Unable to retrieve location",
                    Toast.LENGTH_SHORT
                ).show()
            }
        } catch (e: SecurityException) {
            Toast.makeText(
                this,
                "Location permission required",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}