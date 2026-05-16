package com.channapatna.namma.data.repository

import com.channapatna.namma.data.ChannapatnaDatabase
import com.channapatna.namma.data.entities.Toy
import com.channapatna.namma.data.entities.VerificationHistory
import kotlinx.coroutines.flow.Flow

class ChannapatnaRepository(private val db: ChannapatnaDatabase) {
    val toys = db.toyDao().getAllToys()
    val artisans = db.artisanDao().getAllArtisans()
    val workshops = db.workshopDao().getAllWorkshops()
    val recentVerifications = db.verificationHistoryDao().getRecentVerifications()
    val haleWood = db.educationalContentDao().getContentByType("HALE_WOOD")
    val lacProcess = db.educationalContentDao().getContentByType("LAC_PROCESS")

    suspend fun seed() = db.seed()

    suspend fun verifyToy(toyId: String): Toy? {
        val toy = db.toyDao().getToyById(toyId)
        db.verificationHistoryDao().insertVerification(
            VerificationHistory(
                toyId = toyId,
                toyName = toy?.toyName ?: "Unknown toy",
                verificationDate = System.currentTimeMillis(),
                isValid = toy != null
            )
        )
        return toy
    }

    suspend fun getToy(toyId: String) = db.toyDao().getToyById(toyId)
    suspend fun getArtisan(artisanId: String) = db.artisanDao().getArtisanById(artisanId)
    suspend fun getWorkshop(workshopId: String) = db.workshopDao().getWorkshopById(workshopId)
    fun toysByArtisan(artisanId: String): Flow<List<Toy>> = db.toyDao().getToysByArtisan(artisanId)
    fun searchToys(query: String): Flow<List<Toy>> = db.toyDao().searchToys(query)
    suspend fun addToy(toy: Toy) = db.toyDao().insertToy(toy)
    suspend fun deleteToy(toy: Toy) = db.toyDao().deleteToy(toy)
}
