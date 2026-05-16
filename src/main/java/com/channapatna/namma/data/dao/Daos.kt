package com.channapatna.namma.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.channapatna.namma.data.entities.Artisan
import com.channapatna.namma.data.entities.EducationalContent
import com.channapatna.namma.data.entities.Toy
import com.channapatna.namma.data.entities.VerificationHistory
import com.channapatna.namma.data.entities.Workshop
import kotlinx.coroutines.flow.Flow

@Dao
interface ToyDao {
    @Query("SELECT * FROM toys WHERE toyId = :toyId")
    suspend fun getToyById(toyId: String): Toy?

    @Query("SELECT * FROM toys ORDER BY creationDate DESC")
    fun getAllToys(): Flow<List<Toy>>

    @Query("SELECT * FROM toys WHERE toyType = :type ORDER BY toyName")
    fun getToysByType(type: String): Flow<List<Toy>>

    @Query("SELECT * FROM toys WHERE artisanId = :artisanId ORDER BY toyName")
    fun getToysByArtisan(artisanId: String): Flow<List<Toy>>

    @Query("SELECT * FROM toys WHERE toyName LIKE '%' || :query || '%' OR toyType LIKE '%' || :query || '%' ORDER BY toyName")
    fun searchToys(query: String): Flow<List<Toy>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertToy(toy: Toy)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllToys(toys: List<Toy>)

    @Update
    suspend fun updateToy(toy: Toy)

    @Delete
    suspend fun deleteToy(toy: Toy)
}

@Dao
interface ArtisanDao {
    @Query("SELECT * FROM artisans WHERE artisanId = :artisanId")
    suspend fun getArtisanById(artisanId: String): Artisan?

    @Query("SELECT * FROM artisans ORDER BY artisanName ASC")
    fun getAllArtisans(): Flow<List<Artisan>>

    @Query("SELECT * FROM artisans WHERE workshopId = :workshopId ORDER BY artisanName")
    fun getArtisansByWorkshop(workshopId: String): Flow<List<Artisan>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllArtisans(artisans: List<Artisan>)
}

@Dao
interface WorkshopDao {
    @Query("SELECT * FROM workshops WHERE workshopId = :workshopId")
    suspend fun getWorkshopById(workshopId: String): Workshop?

    @Query("SELECT * FROM workshops ORDER BY workshopName ASC")
    fun getAllWorkshops(): Flow<List<Workshop>>

    @Query("SELECT * FROM workshops")
    suspend fun getAllWorkshopsStatic(): List<Workshop>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllWorkshops(workshops: List<Workshop>)
}

@Dao
interface EducationalContentDao {
    @Query("SELECT * FROM educational_content WHERE contentType = :type ORDER BY stepNumber ASC")
    fun getContentByType(type: String): Flow<List<EducationalContent>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllContent(contentList: List<EducationalContent>)
}

@Dao
interface VerificationHistoryDao {
    @Query("SELECT * FROM verification_history ORDER BY verificationDate DESC LIMIT 10")
    fun getRecentVerifications(): Flow<List<VerificationHistory>>

    @Insert
    suspend fun insertVerification(verification: VerificationHistory)
}
