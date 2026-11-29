package com.example.medimapireland.models

import android.content.Context
import com.example.medimapireland.helpers.exists
import com.example.medimapireland.helpers.read
import com.example.medimapireland.helpers.write
import com.google.gson.GsonBuilder
import com.google.gson.reflect.TypeToken

private const val USER_JSON_FILE = "users.json"

private val userGson = GsonBuilder()
    .setPrettyPrinting()
    .create()

private val userListType =
    object : TypeToken<ArrayList<UserModel>>() {}.type

class UserJSONStore(private val context: Context) : UserStore {

    private var users = ArrayList<UserModel>()
    private var nextId = 1L

    // Load existing users when the application starts
    init {
        if (exists(context, USER_JSON_FILE)) {
            deserialize()
        }

        // Generate the next available user ID
        nextId = (users.maxOfOrNull { it.id } ?: 0L) + 1L
    }

    // Retrieve all registered users
    override fun findAll(): List<UserModel> {
        return users.toList()
    }

    // Find a user by email address
    override fun findByEmail(email: String): UserModel? {
        return users.find {
            it.email.equals(email.trim(), ignoreCase = true)
        }
    }

    // Register a new user and save to JSON
    override fun create(user: UserModel) {
        require(findByEmail(user.email) == null) {
            "Email address already registered"
        }

        user.id = nextId++
        users.add(user)
        serialize()
    }

    // Convert user records into JSON
    private fun serialize() {
        val jsonString = userGson.toJson(users, userListType)
        write(context, USER_JSON_FILE, jsonString)
    }

    // Retrieve user records from JSON
    private fun deserialize() {
        val jsonString = read(context, USER_JSON_FILE)

        users = userGson.fromJson<ArrayList<UserModel>>(
            jsonString,
            userListType
        ) ?: ArrayList()
    }
}