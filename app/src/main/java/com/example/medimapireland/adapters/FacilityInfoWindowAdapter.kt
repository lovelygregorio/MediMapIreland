package com.example.medimapireland.adapters

import android.content.Context
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import com.example.medimapireland.databinding.ItemMapInfoWindowBinding
import com.example.medimapireland.models.HealthcareFacilityModel
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.model.Marker
import java.io.File

// Custom information window for healthcare facility markers
class FacilityInfoWindowAdapter(
    private val context: Context
) : GoogleMap.InfoWindowAdapter {

    // Use the default information window background
    override fun getInfoWindow(marker: Marker): View? {
        return null
    }

    // Display custom healthcare facility information
    override fun getInfoContents(marker: Marker): View? {

        // Retrieve the facility associated with the marker
        val facility = marker.tag as? HealthcareFacilityModel
            ?: return null

        // Inflate the custom XML layout
        val binding = ItemMapInfoWindowBinding.inflate(
            LayoutInflater.from(context)
        )

        // Display healthcare facility details
        binding.mapFacilityName.text = facility.name
        binding.mapFacilityCounty.text = "County: ${facility.county}"
        binding.mapFacilityType.text = "Type: ${facility.facilityType}"
        binding.mapFacilityOwnership.text = "Ownership: ${facility.ownership}"

        // Display available healthcare services
        binding.mapFacilityServices.text =
            "Services: ${facility.services.ifBlank { "Not specified" }}"

        // Retrieve the saved photograph
        val imagePath = facility.image.orEmpty()

        // Display the saved photograph if available
        if (imagePath.isNotBlank() && File(imagePath).exists()) {
            binding.mapFacilityImage.setImageURI(
                Uri.fromFile(File(imagePath))
            )
        } else {
            // Display a placeholder when no photograph exists
            binding.mapFacilityImage.setImageResource(
                android.R.drawable.ic_menu_gallery
            )
        }

        return binding.root
    }
}