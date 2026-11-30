package com.example.medimapireland.models

// Container for unified application data
data class MediMapData(
    var users: ArrayList<UserModel> = ArrayList(),
    var facilities: ArrayList<HealthcareFacilityModel> = ArrayList(),

    // Track whether sample facilities have already been imported
    var sampleDataImported: Boolean = false
)