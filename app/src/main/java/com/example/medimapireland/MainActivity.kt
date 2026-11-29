package com.example.medimapireland

import android.content.Intent
import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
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

        // Initialise the navigation drawer
        setupNavigationDrawer()

        // Open the Add Healthcare Facility screen
        binding.btnAddFacility.setOnClickListener {
            openAddFacility()
        }
        // Open the Healthcare Facility List screen
        binding.btnViewFacilities.setOnClickListener {
            openFacilityList()
        }


        // Open the Healthcare Facilities Map screen
        binding.btnViewFacilitiesMap.setOnClickListener {
            openFacilitiesMap()
        }

        // Display logout confirmation
        binding.btnLogout.setOnClickListener {
            confirmLogout()
        }
    }

    // Navigate to the Healthcare Facilities Map screen
    private fun openFacilitiesMap() {
        val intent = Intent(
            this,
            FacilitiesMapActivity::class.java
        )
        startActivity(intent)
    }

    // Configure the toolbar and navigation drawer
    private fun setupNavigationDrawer() {

        // Use the Material Toolbar as the application action bar
        setSupportActionBar(binding.toolbar)

        // Connect the hamburger icon to the navigation drawer
        val toggle = ActionBarDrawerToggle(
            this,
            binding.drawerLayout,
            binding.toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )

        // Synchronise the toolbar icon with the drawer state
        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // Highlight Home as the current screen
        binding.navigationView.setCheckedItem(R.id.navHome)

        // Handle navigation menu selections
        binding.navigationView.setNavigationItemSelectedListener { item ->

            // Close the drawer after selecting an option
            binding.drawerLayout.closeDrawer(GravityCompat.START)

            when (item.itemId) {
                R.id.navHome -> {
                    // Remain on the home screen
                }

                R.id.navAddFacility -> {
                    openAddFacility()
                }

                R.id.navViewFacilities -> {
                    openFacilityList()
                }

                R.id.navFacilitiesMap -> {
                    openFacilitiesMap()
                }

                R.id.navLogout -> {
                    confirmLogout()
                }

                else -> return@setNavigationItemSelectedListener false
            }

            true
        }

        // Close the navigation drawer when Back is pressed
        onBackPressedDispatcher.addCallback(
            this,
            object : OnBackPressedCallback(true) {

                override fun handleOnBackPressed() {
                    if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
                        binding.drawerLayout.closeDrawer(GravityCompat.START)
                    } else {
                        // Allow normal Android Back navigation
                        isEnabled = false
                        onBackPressedDispatcher.onBackPressed()
                        isEnabled = true
                    }
                }
            }
        )
    }

    // Highlight Home when returning from another screen
    override fun onResume() {
        super.onResume()
        binding.navigationView.setCheckedItem(R.id.navHome)
    }


    // Navigate to the Add Healthcare Facility screen
    private fun openAddFacility() {
        val intent = Intent(
            this,
            HealthcareFacilityActivity::class.java
        )
        startActivity(intent)
    }

    // Navigate to the Healthcare Facility List screen
    private fun openFacilityList() {
        // Create an Intent to navigate to the facility list
        val intent = Intent(
            this,
            HealthcareFacilityListActivity::class.java
        )
        // Launch the screen displaying saved facilities
        startActivity(intent)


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
