package com.channapatna.namma.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "toys")
data class Toy(
    @PrimaryKey val toyId: String,
    val toyName: String,
    val toyNameKannada: String,
    val toyType: String,
    val description: String,
    val descriptionKannada: String,
    val imageUri: String,
    val videoUrl: String,
    val artisanId: String,
    val price: Double,
    val creationDate: Long,
    val verificationCount: Int,
    val dimensions: String = "18 x 12 x 10 cm",
    val weight: String = "350 g",
    val ageRecommendation: String = "3+ years",
    val materials: String = "Hale wood, natural lac dye",
    val isUserAdded: Boolean = false
)

@Entity(tableName = "artisans")
data class Artisan(
    @PrimaryKey val artisanId: String,
    val artisanName: String,
    val artisanNameKannada: String,
    val photoUri: String,
    val workshopId: String,
    val experience: Int,
    val specialization: String,
    val bio: String,
    val bioKannada: String
)

@Entity(tableName = "workshops")
data class Workshop(
    @PrimaryKey val workshopId: String,
    val workshopName: String,
    val workshopNameKannada: String,
    val address: String,
    val latitude: Double,
    val longitude: Double,
    val phoneNumber: String,
    val openingHours: String,
    val imageUri: String,
    val specialization: String = "Traditional wooden toys"
)

@Entity(tableName = "educational_content")
data class EducationalContent(
    @PrimaryKey(autoGenerate = true) val contentId: Int = 0,
    val contentType: String,
    val title: String,
    val titleKannada: String,
    val description: String,
    val descriptionKannada: String,
    val imageUri: String,
    val videoUrl: String,
    val stepNumber: Int
)

@Entity(tableName = "verification_history")
data class VerificationHistory(
    @PrimaryKey(autoGenerate = true) val verificationId: Int = 0,
    val toyId: String,
    val toyName: String,
    val verificationDate: Long,
    val isValid: Boolean
)
