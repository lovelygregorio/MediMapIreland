package com.example.medimapireland.models

// Represents a registered MediMap Ireland user
data class UserModel(
    var id: Long = 0,
    var name: String = "",
    var email: String = "",
    var passwordHash: String = "",
    var passwordSalt: String = ""
)