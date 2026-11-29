package com.example.medimapireland.activities

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.medimapireland.MainActivity
import com.example.medimapireland.databinding.ActivityLoginBinding
import com.example.medimapireland.helpers.SessionManager
import com.example.medimapireland.helpers.verifyPassword
import com.example.medimapireland.main.MainApp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var app: MainApp
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {

        // Display the splash screen when the application launches
        installSplashScreen()

        super.onCreate(savedInstanceState)

        // Initialise View Binding
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Access the shared user store
        app = application as MainApp

        // Initialise session management
        sessionManager = SessionManager(this)

        // Check whether an existing login session is valid
        if (sessionManager.isLoggedIn()) {
            val userExists = app.users.findAll().any {
                it.id == sessionManager.getUserId()
            }

            if (userExists) {
                openHomeScreen()
                return
            } else {
                sessionManager.logout()
            }
        }

        // Handle the login button
        binding.btnLogin.setOnClickListener {
            loginUser()
        }

        // Navigate to the registration screen
        binding.btnGoToRegister.setOnClickListener {
            startActivity(
                Intent(this, RegisterActivity::class.java)
            )
        }
    }

    private fun loginUser() {

        // Retrieve the entered login credentials
        val email = binding.loginEmail.text.toString().trim()
        val password = binding.loginPassword.text.toString()

        // Validate the email address
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.loginEmail.error = "Enter a valid email address"
            binding.loginEmail.requestFocus()
            return
        }

        // Validate the password
        if (password.isBlank()) {
            binding.loginPassword.error = "Please enter your password"
            binding.loginPassword.requestFocus()
            return
        }

        // Find the registered user
        val user = app.users.findByEmail(email)

        if (user == null) {
            showLoginError()
            return
        }

        // Prevent repeated login attempts
        binding.btnLogin.isEnabled = false
        binding.btnGoToRegister.isEnabled = false
        binding.btnLogin.text = "Logging in..."

        // Verify the password on a background thread
        Thread {
            try {
                val validPassword = verifyPassword(
                    password,
                    user.passwordSalt,
                    user.passwordHash
                )

                runOnUiThread {
                    if (!isFinishing && !isDestroyed) {
                        if (validPassword) {

                            // Save the authenticated user's session
                            sessionManager.createSession(user.id)

                            Toast.makeText(
                                this,
                                "Welcome, ${user.name}",
                                Toast.LENGTH_SHORT
                            ).show()

                            // Navigate to the home screen
                            openHomeScreen()
                        } else {
                            showLoginError()
                        }
                    }
                }
            } catch (e: Exception) {
                runOnUiThread {
                    if (!isFinishing && !isDestroyed) {
                        showLoginError()
                    }
                }
            }
        }.start()
    }

    // Display feedback when login fails
    private fun showLoginError() {
        binding.btnLogin.isEnabled = true
        binding.btnGoToRegister.isEnabled = true
        binding.btnLogin.text = "Login"

        Toast.makeText(
            this,
            "Invalid email or password",
            Toast.LENGTH_SHORT
        ).show()
    }

    // Open the home screen and clear the previous activity stack
    private fun openHomeScreen() {
        val intent = Intent(this, MainActivity::class.java)

        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                Intent.FLAG_ACTIVITY_CLEAR_TASK

        startActivity(intent)
        finish()
    }
}