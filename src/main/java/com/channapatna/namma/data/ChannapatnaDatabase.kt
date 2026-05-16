package com.channapatna.namma.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.channapatna.namma.data.dao.ArtisanDao
import com.channapatna.namma.data.dao.EducationalContentDao
import com.channapatna.namma.data.dao.ToyDao
import com.channapatna.namma.data.dao.VerificationHistoryDao
import com.channapatna.namma.data.dao.WorkshopDao
import com.channapatna.namma.data.entities.Artisan
import com.channapatna.namma.data.entities.EducationalContent
import com.channapatna.namma.data.entities.Toy
import com.channapatna.namma.data.entities.VerificationHistory
import com.channapatna.namma.data.entities.Workshop

@Database(
    entities = [Toy::class, Artisan::class, Workshop::class, EducationalContent::class, VerificationHistory::class],
    version = 1,
    exportSchema = false
)
abstract class ChannapatnaDatabase : RoomDatabase() {
    abstract fun toyDao(): ToyDao
    abstract fun artisanDao(): ArtisanDao
    abstract fun workshopDao(): WorkshopDao
    abstract fun educationalContentDao(): EducationalContentDao
    abstract fun verificationHistoryDao(): VerificationHistoryDao

    companion object {
        @Volatile private var INSTANCE: ChannapatnaDatabase? = null

        fun getDatabase(context: Context): ChannapatnaDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    ChannapatnaDatabase::class.java,
                    "channapatna_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
            }
    }

    suspend fun seed() {
        artisanDao().insertAllArtisans(SampleData.artisans)
        workshopDao().insertAllWorkshops(SampleData.workshops)
        toyDao().insertAllToys(SampleData.toys)
        educationalContentDao().insertAllContent(SampleData.education)
    }
}
