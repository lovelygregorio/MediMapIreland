package com.example.medimapireland.models

import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

// Automated unit tests for healthcare facility storage
class HealthcareFacilityMemStoreTest {

    private lateinit var store: HealthcareFacilityMemStore

    // Create a fresh store before each test
    @Before
    fun setup() {
        store = HealthcareFacilityMemStore()
    }

    // Test that a new store contains no facilities
    @Test
    fun testEmptyStore() {
        assertTrue(store.findAll().isEmpty())
    }

    // Test creating a healthcare facility
    @Test
    fun testCreateFacility() {
        val facility = HealthcareFacilityModel(
            name = "Test Hospital",
            county = "Dublin",
            facilityType = "Hospital",
            ownership = "Public"
        )

        store.create(facility)

        assertEquals(1, store.findAll().size)
        assertEquals("Test Hospital", store.findAll().first().name)
    }

    // Test retrieving multiple healthcare facilities
    @Test
    fun testFindAllFacilities() {
        store.create(HealthcareFacilityModel(name = "Test Hospital"))
        store.create(HealthcareFacilityModel(name = "Test GP Clinic"))

        assertEquals(2, store.findAll().size)
    }

    // Test updating an existing healthcare facility
    @Test
    fun testUpdateFacility() {
        val facility = HealthcareFacilityModel(
            name = "Test Hospital",
            county = "Dublin"
        )

        store.create(facility)

        val updatedFacility = facility.copy(
            name = "Updated Hospital",
            county = "Cork"
        )

        store.update(updatedFacility)

        assertEquals(1, store.findAll().size)
        assertEquals("Updated Hospital", store.findAll().first().name)
        assertEquals("Cork", store.findAll().first().county)
    }

    // Test updating a healthcare facility image
    @Test
    fun testUpdateFacilityImage() {
        val facility = HealthcareFacilityModel(
            name = "Test Hospital",
            image = "original.jpg"
        )

        store.create(facility)

        val updatedFacility = facility.copy(
            image = "updated.jpg"
        )

        store.update(updatedFacility)

        assertEquals("updated.jpg", store.findAll().first().image)
    }

    // Test deleting a healthcare facility
    @Test
    fun testDeleteFacility() {
        val facility = HealthcareFacilityModel(
            name = "Test Pharmacy"
        )

        store.create(facility)
        store.delete(facility)

        assertTrue(store.findAll().isEmpty())
    }

    // Test that each facility receives a unique ID
    @Test
    fun testUniqueFacilityIds() {
        val firstFacility = HealthcareFacilityModel(
            name = "Test Hospital"
        )

        val secondFacility = HealthcareFacilityModel(
            name = "Test GP Clinic"
        )

        store.create(firstFacility)
        store.create(secondFacility)

        assertNotEquals(firstFacility.id, secondFacility.id)
    }

    // Test that deleting one facility preserves other facilities
    @Test
    fun testDeletePreservesOtherFacilities() {
        val firstFacility = HealthcareFacilityModel(
            name = "Test Hospital"
        )

        val secondFacility = HealthcareFacilityModel(
            name = "Test Pharmacy"
        )

        store.create(firstFacility)
        store.create(secondFacility)

        store.delete(firstFacility)

        assertEquals(1, store.findAll().size)
        assertEquals("Test Pharmacy", store.findAll().first().name)
    }
}