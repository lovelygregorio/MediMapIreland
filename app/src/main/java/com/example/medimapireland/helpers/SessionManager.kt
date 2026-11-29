package com.example.medimapireland.helpers

import android.content.Context

class SessionManager(context: Context) {

    // Store login session information using SharedPreferences
    private val preferences = context.getSharedPreferences(
        "medimap_session",
        Context.MODE_PRIVATE
    )

    // Save the logged-in user's ID
    fun createSession(userId: Long) {
        preferences.edit()
            .putLong("user_id", userId)
            .apply()
    }

    // Retrieve the logged-in user's ID
    fun getUserId(): Long {
        return preferences.getLong("user_id", -1L)
    }

    // Check whether a user is logged in
    fun isLoggedIn(): Boolean {
        return getUserId() != -1L
    }

    // Clear the session when the user logs out
    fun logout() {
        preferences.edit()
            .clear()
            .apply()
    }
}