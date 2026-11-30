package com.example.medimapireland.models

import android.content.Context
import com.example.medimapireland.helpers.copySampleImage

// Provide initial healthcare facility records for demonstration
object SampleData {

    // Return sample healthcare facilities across Ireland
    fun getFacilities(context: Context): List<HealthcareFacilityModel> {
        return listOf(
            HealthcareFacilityModel(
                name = "Beacon Hospital",
                description = "Private hospital providing specialist medical and surgical care.",
                county = "Dublin",
                facilityType = "Hospital",
                ownership = "Private",
                services = "Cardiology, Orthopaedics, Oncology, General Surgery, Radiology",
                lat = 53.2776,
                lng = -6.2178,
                image = copySampleImage(context, "beacon.jpg")
            ),
            HealthcareFacilityModel(
                name = "Blackrock Clinic",
                description = "Private hospital specialising in advanced treatments and surgery.",
                county = "Dublin",
                facilityType = "Hospital",
                ownership = "Private",
                services = "Cardiology, Cardiac Surgery, Orthopaedics, Ophthalmology, Radiology",
                lat = 53.3025,
                lng = -6.1900,
                image = copySampleImage(context, "blackrock.jpg")
            ),
            HealthcareFacilityModel(
                name = "Boots Pharmacy",
                description = "Community pharmacy providing medicines and healthcare advice.",
                county = "Dublin",
                facilityType = "Pharmacy",
                ownership = "Private",
                services = "Prescription Dispensing, Vaccinations, Medication Advice",
                lat = 53.2860,
                lng = -6.2415,
                image = copySampleImage(context, "boots.jpg")
            ),
            HealthcareFacilityModel(
                name = "McCabes Pharmacy",
                description = "Community pharmacy offering pharmaceutical and healthcare services.",
                county = "Dublin",
                facilityType = "Pharmacy",
                ownership = "Private",
                services = "Prescription Dispensing, Vaccinations, Medication Advice",
                lat = 53.2900,
                lng = -6.2450,
                image = copySampleImage(context, "mccabes.jpg")
            ),
            HealthcareFacilityModel(
                name = "Smiles Dental",
                description = "Dental practice providing preventative and restorative dental care.",
                county = "Dublin",
                facilityType = "Dental Clinic",
                ownership = "Private",
                services = "Dental Examinations, Fillings, Teeth Cleaning, Teeth Whitening",
                lat = 53.3500,
                lng = -6.2600,
                image = copySampleImage(context, "smiles.jpg")
            ),
            HealthcareFacilityModel(
                name = "St James's Hospital",
                description = "Academic teaching hospital providing acute and specialist healthcare.",
                county = "Dublin",
                facilityType = "Hospital",
                ownership = "Public",
                services = "Emergency Department, Oncology, Cardiology, Haematology, General Surgery",
                lat = 53.3395,
                lng = -6.2955,
                image = copySampleImage(context, "st_james.jpg")
            ),
            HealthcareFacilityModel(
                name = "St Vincent's University Hospital",
                description = "Publicly funded teaching hospital providing specialist medical and surgical care.",
                county = "Dublin",
                facilityType = "Hospital",
                ownership = "Voluntary",
                services = "Emergency Department, Liver Transplantation, Hepatology, Cardiology, Oncology",
                lat = 53.3172,
                lng = -6.2147,
                image = copySampleImage(context, "st_vincents.jpg")
            ),
            HealthcareFacilityModel(
                name = "Tallaght University Hospital",
                description = "Teaching hospital providing acute medical care and specialist surgery.",
                county = "Dublin",
                facilityType = "Hospital",
                ownership = "Public",
                services = "Emergency Department, Orthopaedics, Urology, Renal Medicine, Cardiology",
                lat = 53.2915,
                lng = -6.3785,
                image = copySampleImage(context, "tallaght.jpg")
            ),
            HealthcareFacilityModel(
                name = "Truly Dental",
                description = "Modern dental practice providing general and cosmetic dentistry.",
                county = "Dublin",
                facilityType = "Dental Clinic",
                ownership = "Private",
                services = "Dental Implants, Invisalign, Teeth Whitening, Root Canal Treatment",
                lat = 53.3443,
                lng = -6.2645,
                image = copySampleImage(context, "truly.jpg")
            ),
            HealthcareFacilityModel(
                name = "Cork University Hospital",
                description = "Major teaching hospital providing emergency and specialist healthcare.",
                county = "Cork",
                facilityType = "Hospital",
                ownership = "Public",
                services = "Emergency Department, Neurosurgery, Cardiology, Oncology, Intensive Care",
                lat = 51.8835,
                lng = -8.5100,
                image = copySampleImage(context, "cork.jpg")
            ),
            HealthcareFacilityModel(
                name = "University Hospital Galway",
                description = "University teaching hospital providing acute and specialist healthcare.",
                county = "Galway",
                facilityType = "Hospital",
                ownership = "Public",
                services = "Emergency Department, Cardiology, Oncology, Maternity, Orthopaedics",
                lat = 53.2788,
                lng = -9.0653,
                image = copySampleImage(context, "galway.jpg")
            )
        )
    }
}