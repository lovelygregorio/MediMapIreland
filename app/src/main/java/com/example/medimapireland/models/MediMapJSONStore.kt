package com.example.medimapireland.models

import android.content.Context
import com.example.medimapireland.helpers.exists
import com.example.medimapireland.helpers.read
import com.example.medimapireland.helpers.write
import com.google.gson.GsonBuilder

// Name of the unified JSON storage file
private const val MEDIMAP_JSON_FILE = "medimap.json"

// Manage users and healthcare facilities in one JSON file
class MediMapJSONStore(private val context: Context) {

    // Configure Gson to produce readable JSON
    private val gson = GsonBuilder()
        .setPrettyPrinting()
        .create()

    // Container for all application data
    private var data = MediMapData()

    // Generate unique IDs for users and facilities
    private var nextUserId = 1L
    private var nextFacilityId = 1L

    init {
        // Load existing unified JSON data
        if (exists(context, MEDIMAP_JSON_FILE)) {
            deserialize()
        } else {
            // Migrate data from the previous JSON stores
            migrateExistingData()
        }

        // Continue generating IDs from existing records
        nextUserId = (data.users.maxOfOrNull { it.id } ?: 0L) + 1L
        nextFacilityId = (data.facilities.maxOfOrNull { it.id } ?: 0L) + 1L

        // Import sample facilities only once
        if (!data.sampleDataImported) {
            importSampleFacilities()
        }
    }

    // User storage implementation
    val users: UserStore = object : UserStore {

        // Return all registered users
        override fun findAll(): List<UserModel> {
            return data.users.toList()
        }

        // Find a registered user by email address
        override fun findByEmail(email: String): UserModel? {
            return data.users.find {
                it.email.equals(email.trim(), ignoreCase = true)
            }
        }

        // Create and save a new user
        override fun create(user: UserModel) {
            require(findByEmail(user.email) == null) {
                "Email address already registered"
            }

            user.id = nextUserId++
            data.users.add(user)
            serialize()
        }
    }

    // Healthcare facility storage implementation
    val facilities: HealthcareFacilityStore =
        object : HealthcareFacilityStore {

            // Return all saved healthcare facilities
            override fun findAll(): List<HealthcareFacilityModel> {
                return data.facilities.toList()
            }

            // Create and save a new healthcare facility
            override fun create(facility: HealthcareFacilityModel) {
                facility.id = nextFacilityId++
                data.facilities.add(facility)
                serialize()
            }

            // Update an existing healthcare facility
            override fun update(facility: HealthcareFacilityModel) {
                val index = data.facilities.indexOfFirst {
                    it.id == facility.id
                }

                if (index != -1) {
                    data.facilities[index] = facility.copy()
                    serialize()
                }
            }

            // Delete an existing healthcare facility
            override fun delete(facility: HealthcareFacilityModel) {
                data.facilities.removeAll {
                    it.id == facility.id
                }

                serialize()
            }
        }

    // Import sample healthcare facilities without creating duplicates
    private fun importSampleFacilities() {

        // Retrieve bundled sample facilities and their images
        SampleData.getFacilities(context).forEach { facility ->

            // Check whether the facility already exists
            val alreadyExists = data.facilities.any {
                it.name.trim().equals(
                    facility.name.trim(),
                    ignoreCase = true
                )
            }

            // Add only facilities that do not already exist
            if (!alreadyExists) {
                facility.id = nextFacilityId++
                data.facilities.add(facility)
            }
        }

        // Prevent sample facilities from being imported again
        data.sampleDataImported = true

        // Save all application data
        serialize()
    }

    // Convert application data into JSON and save it
    private fun serialize() {
        val jsonString = gson.toJson(data)
        write(context, MEDIMAP_JSON_FILE, jsonString)
    }

    // Read JSON and restore application data
    private fun deserialize() {
        val jsonString = read(context, MEDIMAP_JSON_FILE)

        data = gson.fromJson(
            jsonString,
            MediMapData::class.java
        ) ?: MediMapData()
    }

    // Preserve records from the previous separate JSON files
    private fun migrateExistingData() {

        // Retrieve previously registered users
        val existingUsers = UserJSONStore(context).findAll()

        // Retrieve previously saved healthcare facilities
        val existingFacilities =
            HealthcareFacilityJSONStore(context).findAll()

        // Combine both collections into one data container
        data = MediMapData(
            users = ArrayList(existingUsers),
            facilities = ArrayList(existingFacilities)
        )
    }
}