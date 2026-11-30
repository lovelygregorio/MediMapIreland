package com.example.medimapireland.helpers

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import java.io.File
import java.io.IOException
import java.util.UUID

// Copy a selected image into the application's internal storage
fun saveImage(context: Context, imageUri: Uri): String {

    // Create a directory for healthcare facility images
    val imageDirectory = File(context.filesDir, "images")

    // Create the image directory if it does not exist
    if (!imageDirectory.exists()) {
        imageDirectory.mkdirs()
    }

    // Generate a unique filename to prevent overwriting images
    val fileName = "facility_${UUID.randomUUID()}.jpg"
    val imageFile = File(imageDirectory, fileName)

    // Copy the selected image into internal storage
    try {
        val inputStream = context.contentResolver.openInputStream(imageUri)
            ?: throw IOException("Unable to open selected image")

        inputStream.use { input ->
            imageFile.outputStream().use { output ->
                input.copyTo(output)
            }
        }
        } catch (e: Exception) {
            imageFile.delete()
            throw e
        }
    // Return the saved image path
    return imageFile.absolutePath
}

// Save a photograph captured using the camera
fun saveImage(context: Context, bitmap: Bitmap): String {
    val imageDirectory = File(context.filesDir, "images")

    // Create the image directory if it does not exist
    if (!imageDirectory.exists()) {
        imageDirectory.mkdirs()
    }

    // Generate a unique filename
    val fileName = "facility_${UUID.randomUUID()}.jpg"
    val imageFile = File(imageDirectory, fileName)

    // Save the captured photograph as a JPEG file
    try {
        imageFile.outputStream().use { output ->
            if (!bitmap.compress(Bitmap.CompressFormat.JPEG, 90, output)) {
                throw IOException("Unable to save photograph")
            }
        }
    } catch (e: Exception) {
        imageFile.delete()
        throw e
    }

    // Return the saved image path
    return imageFile.absolutePath
}
// Copy a bundled sample image into internal storage
fun copySampleImage(context: Context, fileName: String): String {
    val imageDirectory = File(context.filesDir, "images")
    imageDirectory.mkdirs()

    val imageFile = File(imageDirectory, "sample_$fileName")

    return try {
        context.assets.open("images/$fileName").use { input ->
            imageFile.outputStream().use { output ->
                input.copyTo(output)
            }
        }

        // Return the internal image file path
        imageFile.absolutePath
    } catch (e: Exception) {
        // Remove incomplete files and use the default placeholder
        imageFile.delete()
        ""
    }
}