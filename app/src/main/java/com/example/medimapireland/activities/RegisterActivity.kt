package com.example.medimapireland.activities

import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.medimapireland.databinding.ActivityRegisterBinding
import com.example.medimapireland.helpers.generateSalt
import com.example.medimapireland.helpers.hashPassword
import com.example.medimapireland.main.MainApp
import com.example.medimapireland.models.UserModel

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding
    private lateinit var app: MainApp

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialise View Binding
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Access the shared user store
        app = application as MainApp

        // Handle the registration button
        binding.btnRegister.setOnClickListener {
            registerUser()
        }

        // Return to the login screen
        binding.btnGoToLogin.setOnClickListener {
            finish()
        }
    }

    private fun registerUser() {

        // Retrieve the entered registration details
        val name = binding.registerName.text.toString().trim()
        val email = binding.registerEmail.text.toString().trim()
        val password = binding.registerPassword.text.toString()
        val confirmPassword =
            binding.registerConfirmPassword.text.toString()

        // Validate the user's full name
        if (name.isBlank()) {
            binding.registerName.error = "Please enter your name"
            binding.registerName.requestFocus()
            return
        }

        // Validate the email address
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.registerEmail.error = "Enter a valid email address"
            binding.registerEmail.requestFocus()
            return
        }

        // Validate the password length
        if (password.length < 8) {
            binding.registerPassword.error =
                "Password must contain at least 8 characters"
            binding.registerPassword.requestFocus()
            return
        }

        // Check that both passwords match
        if (password != confirmPassword) {
            binding.registerConfirmPassword.error =
                "Passwords do not match"
            binding.registerConfirmPassword.requestFocus()
            return
        }

        // Prevent duplicate email registrations
        if (app.users.findByEmail(email) != null) {
            binding.registerEmail.error = "Email already registered"
            binding.registerEmail.requestFocus()
            return
        }

        // Prevent repeated registration attempts
        binding.btnRegister.isEnabled = false
        binding.btnRegister.text = "Creating account..."

        // Perform password hashing on a background thread
        Thread {
            try {
                val salt = generateSalt()
                val passwordHash = hashPassword(password, salt)

                // Create a new user without storing the plain password
                val user = UserModel(
                    name = name,
                    email = email,
                    passwordHash = passwordHash,
                    passwordSalt = salt
                )

                runOnUiThread {
                    if (!isFinishing && !isDestroyed) {
                        try {
                            // Save the registered user to JSON
                            app.users.create(user)

                            Toast.makeText(
                                this,
                                "Account created successfully",
                                Toast.LENGTH_SHORT
                            ).show()

                            // Return to the login screen
                            finish()
                        } catch (e: Exception) {
                            showRegistrationError()
                        }
                    }
                }
            } catch (e: Exception) {
                runOnUiThread {
                    if (!isFinishing && !isDestroyed) {
                        showRegistrationError()
                    }
                }
            }
        }.start()
    }

    // Display an error if registration fails
    private fun showRegistrationError() {
        binding.btnRegister.isEnabled = true
        binding.btnRegister.text = "Register"

        Toast.makeText(
            this,
            "Unable to create account. Please try again.",
            Toast.LENGTH_SHORT
        ).show()
    }
}