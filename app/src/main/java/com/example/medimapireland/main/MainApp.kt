
package com.example.medimapireland.main

import android.app.Application
import com.example.medimapireland.models.HealthcareFacilityStore
import com.example.medimapireland.models.MediMapJSONStore
import com.example.medimapireland.models.UserStore

// Main application class for MediMap Ireland
class MainApp : Application() {

    // Shared storage for healthcare facilities
    lateinit var facilities: HealthcareFacilityStore

    // Shared registered user storage
    lateinit var users: UserStore


    override fun onCreate() {
        super.onCreate()

        // Initialise the unified JSON store
        val unifiedStore = MediMapJSONStore(this)

        // Access healthcare facilities from the unified store
        facilities = unifiedStore.facilities

        // Access registered users from the unified store
        users = unifiedStore.users
    }
}