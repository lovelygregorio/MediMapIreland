package com.example.medimapireland.helpers

import android.util.Base64
import java.security.SecureRandom
import java.security.MessageDigest
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.PBEKeySpec

// Generate a unique random salt for each user
fun generateSalt(): String {
    val salt = ByteArray(16)
    SecureRandom().nextBytes(salt)
    return Base64.encodeToString(salt, Base64.NO_WRAP)
}

// Convert a password into a secure password hash
fun hashPassword(password: String, salt: String): String {
    val saltBytes = Base64.decode(salt, Base64.NO_WRAP)

    val specification = PBEKeySpec(
        password.toCharArray(),
        saltBytes,
        600000,
        256
    )

    return try {
        val factory = SecretKeyFactory.getInstance(
            "PBKDF2WithHmacSHA256"
        )

        val hash = factory.generateSecret(specification).encoded

        Base64.encodeToString(hash, Base64.NO_WRAP)
    } finally {
        specification.clearPassword()
    }
}

// Verify the password entered during login
fun verifyPassword(
    password: String,
    salt: String,
    storedHash: String
): Boolean {
    val enteredHash = hashPassword(password, salt)

    return MessageDigest.isEqual(
        Base64.decode(enteredHash, Base64.NO_WRAP),
        Base64.decode(storedHash, Base64.NO_WRAP)
    )
}