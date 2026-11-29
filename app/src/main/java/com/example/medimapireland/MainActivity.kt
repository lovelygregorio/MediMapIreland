package com.example.medimapireland

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.medimapireland.activities.FacilitiesMapActivity
import com.example.medimapireland.activities.HealthcareFacilityActivity
import com.example.medimapireland.activities.HealthcareFacilityListActivity
import com.example.medimapireland.activities.LoginActivity
import com.example.medimapireland.databinding.ActivityMainBinding
import com.example.medimapireland.helpers.SessionManager
import com.example.medimapireland.main.MainApp


// Main screen of MediMap Ireland
class MainActivity : AppCompatActivity() {

    // Connect Kotlin to the activity_main.xml layout
    private lateinit var binding: ActivityMainBinding
    private lateinit var app: MainApp
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        // Initialise View Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Access shared application data
        app = application as MainApp

        // Initialise session management
        sessionManager = SessionManager(this)


        // Retrieve the currently authenticated user
        val currentUser = app.users.findAll().find {
            it.id == sessionManager.getUserId()
        }

        // Prevent unauthenticated access to the home screen
        if (!sessionManager.isLoggedIn() || currentUser == null) {
            logout()
            return
        }

        // Display a personalised welcome message
        binding.tvWelcome.text = "Welcome, ${currentUser.name}!"


        // Open the Add Healthcare Facility screen
        binding.btnAddFacility.setOnClickListener {

            // Intent tells Android which Activity to open
            val intent = Intent(
                this,
                HealthcareFacilityActivity::class.java
            )
            startActivity(intent)
        }

        // Open the Healthcare Facility List screen
        binding.btnViewFacilities.setOnClickListener {

            // Create an Intent to navigate to the facility list
            val intent = Intent(
                this,
                HealthcareFacilityListActivity::class.java
            )
            // Launch the screen displaying saved facilities
            startActivity(intent)

        }
        // Open the map displaying all saved healthcare facilities
        binding.btnViewFacilitiesMap.setOnClickListener {
            val intent = Intent(this, FacilitiesMapActivity::class.java)
            startActivity(intent)
        }
        // Display logout confirmation
        binding.btnLogout.setOnClickListener {
            confirmLogout()
        }
    }
        // Ask the user to confirm before signing out
        private fun confirmLogout() {
            AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Are you sure you want to log out?")
                .setPositiveButton("Logout") { _, _ ->
                    logout()
                }
                .setNegativeButton("Cancel", null)
                .show()
        }

        // Clear the login session and return to the login screen
        private fun logout() {
            sessionManager.logout()

            val intent = Intent(this, LoginActivity::class.java)

            // Clear the activity stack to prevent access using Back
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_CLEAR_TASK

            startActivity(intent)
            finish()
        }
    }
