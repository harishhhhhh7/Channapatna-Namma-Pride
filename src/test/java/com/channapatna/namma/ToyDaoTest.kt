package com.channapatna.namma

import com.channapatna.namma.data.SampleData
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

class ToyDaoTest {
    @Test
    fun verificationReturnsCorrectArtisan() {
        val toy = SampleData.toys.firstOrNull { it.toyId == "123456" }
        val artisan = toy?.let { foundToy -> SampleData.artisans.firstOrNull { it.artisanId == foundToy.artisanId } }
        assertNotNull(toy)
        assertEquals("Ravi Kumar", artisan?.artisanName)
    }

    @Test
    fun mapHasAtLeastFiveWorkshops() {
        assertEquals(5, SampleData.workshops.size)
    }

    @Test
    fun searchFindsRockingHorse() {
        val result = SampleData.toys.filter { it.toyName.contains("Horse", ignoreCase = true) }
        assertEquals("Rocking Horse", result.single().toyName)
    }
}
