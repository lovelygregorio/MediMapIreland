
package com.example.medimapireland.main

import android.app.Application
import com.example.medimapireland.models.HealthcareFacilityJSONStore
import com.example.medimapireland.models.HealthcareFacilityStore
import com.example.medimapireland.models.UserJSONStore
import com.example.medimapireland.models.UserStore

// Main application class for MediMap Ireland
class MainApp : Application() {

    // Shared storage for healthcare facilities
    lateinit var facilities: HealthcareFacilityStore
    lateinit var users: UserStore


    override fun onCreate() {
        super.onCreate()

        // Initialise persistent JSON storage
        facilities = HealthcareFacilityJSONStore(this)

        // Initialise registered user storage
        users = UserJSONStore(this)
    }
}