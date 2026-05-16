package com.channapatna.namma

import android.app.Application
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.channapatna.namma.data.entities.Artisan
import com.channapatna.namma.data.entities.EducationalContent
import com.channapatna.namma.data.entities.Toy
import com.channapatna.namma.data.entities.VerificationHistory
import com.channapatna.namma.data.entities.Workshop
import com.channapatna.namma.data.repository.ChannapatnaRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.util.Locale

data class VerificationUiState(
    val toy: Toy? = null,
    val artisan: Artisan? = null,
    val message: String? = null,
    val isValid: Boolean? = null
)

class AppViewModel(application: Application) : AndroidViewModel(application) {
    private val repo: ChannapatnaRepository = (application as ChannapatnaApplication).repository
    private val prefs = application.getSharedPreferences("settings", Context.MODE_PRIVATE)

    val isKannada = MutableStateFlow(prefs.getBoolean("kn", false))
    val selectedTab = MutableStateFlow(0)
    val verification = MutableStateFlow(VerificationUiState())
    val search = MutableStateFlow("")
    val selectedType = MutableStateFlow("All")
    val selectedToy = MutableStateFlow<Toy?>(null)
    val selectedArtisan = MutableStateFlow<Artisan?>(null)
    val selectedWorkshop = MutableStateFlow<Workshop?>(null)
    val videoTitle = MutableStateFlow("")

    val toys: StateFlow<List<Toy>> = combine(search, selectedType) { q, type -> q to type }
        .flatMapLatest { (q, type) -> if (q.isBlank()) repo.toys else repo.searchToys(q) }
        .combine(selectedType) { list, type ->
            if (type == "All") list else list.filter { it.toyType == type }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val artisans = repo.artisans.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val workshops = repo.workshops.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val history = repo.recentVerifications.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList<VerificationHistory>())
    val haleWood = repo.haleWood.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList<EducationalContent>())
    val lacProcess = repo.lacProcess.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList<EducationalContent>())

    init {
        viewModelScope.launch(Dispatchers.IO) { repo.seed() }
    }

    fun toggleLanguage() {
        val next = !isKannada.value
        isKannada.value = next
        prefs.edit().putBoolean("kn", next).apply()
    }

    fun verifyToy(id: String) {
        viewModelScope.launch {
            val normalized = id.trim()
            if (!normalized.matches(Regex("\\d{6}"))) {
                verification.value = VerificationUiState(message = "Enter a valid 6-digit ID", isValid = false)
                return@launch
            }
            val toy = repo.verifyToy(normalized)
            val artisan = toy?.let { repo.getArtisan(it.artisanId) }
            verification.value = if (toy == null) {
                VerificationUiState(message = "ID Not Found", isValid = false)
            } else {
                VerificationUiState(toy = toy, artisan = artisan, message = "Authentic Channapatna Toy!", isValid = true)
            }
        }
    }

    fun openToy(toy: Toy) {
        selectedToy.value = toy
    }

    fun openArtisan(artisanId: String) {
        viewModelScope.launch { selectedArtisan.value = repo.getArtisan(artisanId) }
    }

    fun openWorkshop(workshop: Workshop) {
        selectedWorkshop.value = workshop
    }

    fun openVideo(title: String) {
        videoTitle.value = title
    }

    fun addToy(name: String, type: String, price: Double, description: String, imageUri: String) {
        viewModelScope.launch {
            val toy = Toy(
                toyId = (100000..999999).random().toString(),
                toyName = name.ifBlank { "New Toy" },
                toyNameKannada = name.ifBlank { "ಹೊಸ ಆಟಿಕೆ" },
                toyType = type.ifBlank { "User Added" },
                description = description.ifBlank { "User-added authentic toy with compressed gallery image." },
                descriptionKannada = description.ifBlank { "ಬಳಕೆದಾರ ಸೇರಿಸಿದ ಆಟಿಕೆ." },
                imageUri = imageUri,
                videoUrl = "mock://user-video",
                artisanId = "ART001",
                price = price,
                creationDate = System.currentTimeMillis(),
                verificationCount = 0,
                isUserAdded = true
            )
            repo.addToy(toy)
            selectedToy.value = toy
        }
    }

    fun deleteToy(toy: Toy) {
        viewModelScope.launch {
            repo.deleteToy(toy)
            selectedToy.value = null
        }
    }

    suspend fun compressImage(uri: Uri): String = withContext(Dispatchers.IO) {
        val context = getApplication<Application>()
        val input = context.contentResolver.openInputStream(uri) ?: return@withContext ""
        val bitmap = BitmapFactory.decodeStream(input)
        val scaled = scaleBitmap(bitmap, 1280)
        val dir = File(context.filesDir, "toy_images").apply { mkdirs() }
        val file = File(dir, "toy_${System.currentTimeMillis()}.jpg")
        FileOutputStream(file).use { out -> scaled.compress(Bitmap.CompressFormat.JPEG, 78, out) }
        file.toURI().toString()
    }

    private fun scaleBitmap(bitmap: Bitmap, maxSide: Int): Bitmap {
        val longest = maxOf(bitmap.width, bitmap.height)
        if (longest <= maxSide) return bitmap
        val ratio = maxSide.toFloat() / longest
        return Bitmap.createScaledBitmap(bitmap, (bitmap.width * ratio).toInt(), (bitmap.height * ratio).toInt(), true)
    }

    fun price(value: Double): String = String.format(Locale("en", "IN"), "₹%,.0f", value)
}
