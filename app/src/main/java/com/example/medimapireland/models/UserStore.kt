package com.example.medimapireland.models

// Defines the operations required for user management
interface UserStore {

    // Retrieve all registered users
    fun findAll(): List<UserModel>

    // Find a registered user by email
    fun findByEmail(email: String): UserModel?

    // Register a new user
    fun create(user: UserModel)
}