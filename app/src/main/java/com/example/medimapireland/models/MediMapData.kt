package com.example.medimapireland.models

// Represents the combined data stored in a single JSON file
data class MediMapData(

    // Stores all registered users
    var users: ArrayList<UserModel> = ArrayList(),

    // Stores all saved healthcare facilities
    var facilities: ArrayList<HealthcareFacilityModel> = ArrayList()
)