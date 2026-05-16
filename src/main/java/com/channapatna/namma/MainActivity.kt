package com.channapatna.namma

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Directions
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import coil.compose.AsyncImage
import com.channapatna.namma.data.entities.Artisan
import com.channapatna.namma.data.entities.EducationalContent
import com.channapatna.namma.data.entities.Toy
import com.channapatna.namma.data.entities.VerificationHistory
import com.channapatna.namma.data.entities.Workshop
import com.channapatna.namma.ui.theme.ChannapatnaTheme
import com.channapatna.namma.ui.theme.LacGreen
import com.channapatna.namma.ui.theme.LightBrown
import com.channapatna.namma.ui.theme.PrideRed
import com.channapatna.namma.ui.theme.ToyYellow
import com.channapatna.namma.ui.theme.WarmCream
import com.channapatna.namma.ui.theme.WoodBrown
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private val viewModel: AppViewModel by viewModels {
        ViewModelProvider.AndroidViewModelFactory.getInstance(application)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ChannapatnaTheme {
                PrideApp(viewModel)
            }
        }
    }
}

private enum class Screen { Main, VerifyResult, ToyDetails, Artisan, Workshop, Video, AddToy }

private data class Txt(
    val home: String,
    val verify: String,
    val howMade: String,
    val makers: String,
    val catalog: String,
    val enterId: String,
    val authentic: String,
    val notFound: String,
    val addToy: String,
    val delete: String
)

private fun strings(kn: Boolean) = if (kn) {
    Txt("ಮುಖಪುಟ", "ನನ್ನ ಆಟಿಕೆ ಪರಿಶೀಲಿಸಿ", "ಹೇಗೆ ತಯಾರಿಸಲಾಗುತ್ತದೆ", "ಕಾರಿಗರರು", "ಕ್ಯಾಟಲಾಗ್", "6 ಅಂಕಿಯ ID ನಮೂದಿಸಿ", "ನಿಜವಾದ ಚನ್ನಪಟ್ಟಣ ಆಟಿಕೆ!", "ID ಸಿಗಲಿಲ್ಲ", "ಆಟಿಕೆ ಸೇರಿಸಿ", "ಅಳಿಸಿ")
} else {
    Txt("Home", "Verify My Toy", "How It's Made", "Meet the Maker", "Catalog", "Enter 6-digit Toy ID", "Authentic Channapatna Toy!", "ID Not Found", "Add Toy", "Delete")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PrideApp(vm: AppViewModel) {
    val kn by vm.isKannada.collectAsState()
    val tab by vm.selectedTab.collectAsState()
    val t = strings(kn)
    var screen by remember { mutableStateOf(Screen.Main) }
    val selectedToy by vm.selectedToy.collectAsState()
    val selectedArtisan by vm.selectedArtisan.collectAsState()
    val selectedWorkshop by vm.selectedWorkshop.collectAsState()
    val videoTitle by vm.videoTitle.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(if (kn) "ಚನ್ನಪಟ್ಟಣ ನಮ್ಮ ಹೆಮ್ಮೆ" else "Channapatna Namma Pride", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    if (screen != Screen.Main) IconButton(onClick = { screen = Screen.Main }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = vm::toggleLanguage) {
                        Icon(Icons.Default.Language, contentDescription = "Switch language")
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = WarmCream)
            )
        },
        bottomBar = {
            if (screen == Screen.Main) BottomNav(tab, t) { vm.selectedTab.value = it }
        },
        floatingActionButton = {
            if (screen == Screen.Main && tab == 3) FloatingActionButton(onClick = { screen = Screen.AddToy }, containerColor = LacGreen) {
                Icon(Icons.Default.Add, contentDescription = t.addToy)
            }
        },
        containerColor = WarmCream
    ) { padding ->
        Box(Modifier.padding(padding).fillMaxSize()) {
            when (screen) {
                Screen.Main -> when (tab) {
                    0 -> HomeScreen(vm, t, kn) { screen = Screen.VerifyResult }
                    1 -> EducationScreen(vm, kn) { title -> vm.openVideo(title); screen = Screen.Video }
                    2 -> WorkshopScreen(vm, kn) { vm.openWorkshop(it); screen = Screen.Workshop }
                    3 -> CatalogScreen(vm, kn, onToy = { vm.openToy(it); screen = Screen.ToyDetails }, onAdd = { screen = Screen.AddToy })
                }
                Screen.VerifyResult -> VerificationResultScreen(vm, t, kn, onToy = { vm.openToy(it); screen = Screen.ToyDetails }, onArtisan = { vm.openArtisan(it); screen = Screen.Artisan }, onVideo = { vm.openVideo(it); screen = Screen.Video })
                Screen.ToyDetails -> selectedToy?.let { ToyDetailsScreen(vm, it, t, kn, onArtisan = { vm.openArtisan(it); screen = Screen.Artisan }, onVideo = { vm.openVideo(it); screen = Screen.Video }) }
                Screen.Artisan -> selectedArtisan?.let { ArtisanScreen(vm, it, kn, onToy = { vm.openToy(it); screen = Screen.ToyDetails }) }
                Screen.Workshop -> selectedWorkshop?.let { WorkshopDetailsScreen(vm, it, kn, onArtisan = { vm.openArtisan(it); screen = Screen.Artisan }) }
                Screen.Video -> VideoScreen(videoTitle, kn)
                Screen.AddToy -> AddToyScreen(vm, t) { screen = Screen.ToyDetails }
            }
        }
    }
}

@Composable
private fun BottomNav(tab: Int, t: Txt, onSelect: (Int) -> Unit) {
    val items = listOf(t.home to Icons.Default.Home, t.howMade to Icons.Default.Info, t.makers to Icons.Default.Map, t.catalog to Icons.Default.GridView)
    NavigationBar(containerColor = Color.White) {
        items.forEachIndexed { index, item ->
            NavigationBarItem(selected = tab == index, onClick = { onSelect(index) }, icon = { Icon(item.second, null) }, label = { Text(item.first, maxLines = 1, overflow = TextOverflow.Ellipsis) })
        }
    }
}

@Composable
private fun HomeScreen(vm: AppViewModel, t: Txt, kn: Boolean, showResult: () -> Unit) {
    val history by vm.history.collectAsState()
    val toys by vm.toys.collectAsState()
    var id by remember { mutableStateOf("") }
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            HeroCard(t.verify, if (kn) "ಆಟಿಕೆಯ ಕಥೆ ಮತ್ತು ನಿಜಾಸ್ತಿತ್ವ ತಿಳಿದುಕೊಳ್ಳಿ" else "Turn a toy into a piece of heritage")
        }
        item {
            PrideCard {
                Text(t.enterId, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = id,
                    onValueChange = { id = it.filter(Char::isDigit).take(6) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    placeholder = { Text("123456") }
                )
                Spacer(Modifier.height(10.dp))
                Button(onClick = { vm.verifyToy(id); showResult() }, modifier = Modifier.fillMaxWidth()) {
                    Icon(Icons.Default.CheckCircle, null)
                    Spacer(Modifier.width(8.dp))
                    Text(if (kn) "ದೃಢೀಕರಿಸಿ" else "Verify Authenticity")
                }
            }
        }
        item { Text(if (kn) "ಪ್ರಮುಖ ಆಟಿಕೆಗಳು" else "Featured Toys", fontSize = 20.sp, fontWeight = FontWeight.Bold) }
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(toys.take(5)) { ToyMiniCard(vm, it, kn) }
            }
        }
        item { Text(if (kn) "ಇತ್ತೀಚಿನ ಪರಿಶೀಲನೆಗಳು" else "Recent Verifications", fontSize = 20.sp, fontWeight = FontWeight.Bold) }
        items(history) { HistoryRow(it) }
    }
}

@Composable
private fun VerificationResultScreen(vm: AppViewModel, t: Txt, kn: Boolean, onToy: (Toy) -> Unit, onArtisan: (String) -> Unit, onVideo: (String) -> Unit) {
    val result by vm.verification.collectAsState()
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            PrideCard(horizontal = Alignment.CenterHorizontally) {
                Icon(if (result.isValid == true) Icons.Default.CheckCircle else Icons.Default.Warning, null, tint = if (result.isValid == true) LacGreen else PrideRed, modifier = Modifier.size(86.dp))
                Text(if (result.isValid == true) t.authentic else t.notFound, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text(result.message.orEmpty(), color = LightBrown)
            }
        }
        result.toy?.let { toy ->
            item { ToyWideCard(vm, toy, kn, onClick = { onToy(toy) }) }
            item {
                result.artisan?.let { artisan ->
                    ArtisanCard(artisan, kn) { onArtisan(artisan.artisanId) }
                }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(onClick = { onVideo(toy.toyName) }, modifier = Modifier.weight(1f)) { Icon(Icons.Default.PlayArrow, null); Text(if (kn) "ವೀಡಿಯೊ" else "How It's Made") }
                    ShareButton("${toy.toyName} verified as authentic Channapatna toy, ID ${toy.toyId}")
                }
            }
        } ?: item {
            PrideCard {
                Text(if (kn) "ID ಪರಿಶೀಲಿಸಿ ಮತ್ತೆ ಪ್ರಯತ್ನಿಸಿ. ನಿಜವಾದ ಆಟಿಕೆಗಳಲ್ಲಿ 6 ಅಂಕಿಯ ID ಇರುತ್ತದೆ." else "Please check the ID and try again. Authentic toys carry a 6-digit verification ID.")
            }
        }
    }
}

@Composable
private fun CatalogScreen(vm: AppViewModel, kn: Boolean, onToy: (Toy) -> Unit, onAdd: () -> Unit) {
    val toys by vm.toys.collectAsState()
    val query by vm.search.collectAsState()
    val selectedType by vm.selectedType.collectAsState()
    val types = listOf("All") + toys.map { it.toyType }.distinct().sorted()
    Column(Modifier.fillMaxSize().padding(12.dp)) {
        OutlinedTextField(value = query, onValueChange = { vm.search.value = it }, modifier = Modifier.fillMaxWidth(), leadingIcon = { Icon(Icons.Default.Search, null) }, placeholder = { Text(if (kn) "ಹುಡುಕಿ" else "Search toys") })
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(vertical = 10.dp)) {
            items(types) { type -> AssistChip(onClick = { vm.selectedType.value = type }, label = { Text(type) }, leadingIcon = { if (selectedType == type) Icon(Icons.Default.CheckCircle, null, Modifier.size(16.dp)) }) }
        }
        if (toys.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text(if (kn) "ಫಲಿತಾಂಶ ಇಲ್ಲ" else "No results") }
        } else {
            LazyVerticalGrid(columns = GridCells.Fixed(2), contentPadding = PaddingValues(bottom = 84.dp), horizontalArrangement = Arrangement.spacedBy(10.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(toys) { ToyGridCard(vm, it, kn, onToy) }
            }
        }
    }
}

@Composable
private fun ToyDetailsScreen(vm: AppViewModel, toy: Toy, t: Txt, kn: Boolean, onArtisan: (String) -> Unit, onVideo: (String) -> Unit) {
    val context = LocalContext.current
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { ToyImage(toy, Modifier.fillMaxWidth().height(260.dp).clip(RoundedCornerShape(8.dp))) }
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(if (kn) toy.toyNameKannada else toy.toyName, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                    Text("${vm.price(toy.price)} • ID: ${toy.toyId}", color = PrideRed, fontWeight = FontWeight.SemiBold)
                }
                IconButton(onClick = { share(context, "${toy.toyName} ${vm.price(toy.price)} ID ${toy.toyId}") }) { Icon(Icons.Default.Share, null) }
            }
        }
        item {
            PrideCard {
                Text(if (kn) toy.descriptionKannada else toy.description)
                Spacer(Modifier.height(8.dp))
                Text("Materials: ${toy.materials}\nDimensions: ${toy.dimensions}\nWeight: ${toy.weight}\nAge: ${toy.ageRecommendation}")
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(onClick = { onArtisan(toy.artisanId) }, modifier = Modifier.weight(1f)) { Text(if (kn) "ಕಾರಿಗರರ ಮಾಹಿತಿ" else "View Artisan") }
                Button(onClick = { onVideo(toy.toyName) }, modifier = Modifier.weight(1f)) { Icon(Icons.Default.PlayArrow, null); Text(if (kn) "ವೀಡಿಯೊ" else "Video") }
            }
        }
        item {
            Button(onClick = { vm.deleteToy(toy) }, modifier = Modifier.fillMaxWidth()) {
                Icon(Icons.Default.Delete, null)
                Spacer(Modifier.width(8.dp))
                Text(t.delete)
            }
        }
    }
}

@Composable
private fun EducationScreen(vm: AppViewModel, kn: Boolean, onVideo: (String) -> Unit) {
    val hale by vm.haleWood.collectAsState()
    val lac by vm.lacProcess.collectAsState()
    var tab by remember { mutableStateOf(0) }
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { tab = 0 }, modifier = Modifier.weight(1f)) { Text(if (kn) "ಆಲದ ಮರ" else "Hale Wood") }
            Button(onClick = { tab = 1 }, modifier = Modifier.weight(1f)) { Text(if (kn) "ಲಾಕ್ ಬಣ್ಣ" else "Lac Process") }
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.padding(top = 12.dp)) {
            items(if (tab == 0) hale else lac) { StepCard(it, kn, onVideo) }
        }
    }
}

@Composable
private fun WorkshopScreen(vm: AppViewModel, kn: Boolean, onWorkshop: (Workshop) -> Unit) {
    val workshops by vm.workshops.collectAsState()
    val center = remember(workshops) {
        workshops.firstOrNull()?.let { LatLng(it.latitude, it.longitude) } ?: LatLng(12.6516, 77.2067)
    }
    val cameraState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(center, 12.5f)
    }

    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            PrideCard {
                Text(if (kn) "ಚನ್ನಪಟ್ಟಣ ಕಾರ್ಯಾಗಾರ ನಕ್ಷೆ" else "Channapatna Workshop Map", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text(if (kn) "5 ಕಾರ್ಯಾಗಾರ ಪಿನ್‌ಗಳು" else "${workshops.size} workshop pins", color = LightBrown)
                GoogleMap(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                        .padding(top = 12.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    cameraPositionState = cameraState,
                    properties = MapProperties(isMyLocationEnabled = false),
                    uiSettings = MapUiSettings(zoomControlsEnabled = false)
                ) {
                    workshops.forEach { workshop ->
                        Marker(
                            state = MarkerState(position = LatLng(workshop.latitude, workshop.longitude)),
                            title = if (kn) workshop.workshopNameKannada else workshop.workshopName,
                            snippet = workshop.address
                        )
                    }
                }
            }
        }
        items(workshops) { workshop -> WorkshopCard(workshop, kn, onWorkshop) }
    }
}

@Composable
private fun WorkshopDetailsScreen(vm: AppViewModel, workshop: Workshop, kn: Boolean, onArtisan: (String) -> Unit) {
    val artisans by vm.artisans.collectAsState()
    val context = LocalContext.current
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            HeroCard(if (kn) workshop.workshopNameKannada else workshop.workshopName, workshop.specialization)
        }
        item {
            PrideCard {
                Text(workshop.address)
                Text(workshop.phoneNumber)
                Text(workshop.openingHours)
                Button(onClick = { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("geo:${workshop.latitude},${workshop.longitude}?q=${Uri.encode(workshop.address)}"))) }) {
                    Icon(Icons.Default.Directions, null)
                    Text(if (kn) "ದಾರಿಯನ್ನು ತೋರಿಸಿ" else "Get Directions")
                }
            }
        }
        item { Text(if (kn) "ಈ ಕಾರ್ಯಾಗಾರದ ಕಾರಿಗರರು" else "Artisans at this workshop", fontWeight = FontWeight.Bold, fontSize = 20.sp) }
        items(artisans.filter { it.workshopId == workshop.workshopId }) { ArtisanCard(it, kn) { onArtisan(it.artisanId) } }
    }
}

@Composable
private fun ArtisanScreen(vm: AppViewModel, artisan: Artisan, kn: Boolean, onToy: (Toy) -> Unit) {
    val toys by vm.toys.collectAsState()
    val workshops by vm.workshops.collectAsState()
    val workshop = workshops.firstOrNull { it.workshopId == artisan.workshopId }
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            PrideCard(horizontal = Alignment.CenterHorizontally) {
                Avatar(artisan.artisanName, 96)
                Text(if (kn) artisan.artisanNameKannada else artisan.artisanName, fontSize = 26.sp, fontWeight = FontWeight.Bold)
                AssistChip(onClick = {}, label = { Text("${artisan.experience}+ years") })
                Text(artisan.specialization, color = LightBrown)
            }
        }
        item { PrideCard { Text(if (kn) artisan.bioKannada else artisan.bio) } }
        item { PrideCard { Text(workshop?.let { if (kn) it.workshopNameKannada else it.workshopName } ?: artisan.workshopId) } }
        item { Text(if (kn) "ಇವರ ಆಟಿಕೆಗಳು" else "Toys by this artisan", fontSize = 20.sp, fontWeight = FontWeight.Bold) }
        items(toys.filter { it.artisanId == artisan.artisanId }) { ToyWideCard(vm, it, kn) { onToy(it) } }
    }
}

@Composable
private fun VideoScreen(title: String, kn: Boolean) {
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Box(Modifier.fillMaxWidth().height(260.dp).clip(RoundedCornerShape(8.dp)).background(WoodBrown), contentAlignment = Alignment.Center) {
                Icon(Icons.Default.PlayArrow, null, tint = ToyYellow, modifier = Modifier.size(96.dp))
            }
        }
        item {
            PrideCard {
                Text(title, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text(if (kn) "ಇದು ಮಾಕ್ ವೀಡಿಯೊ ಪ್ಲೇಯರ್: ಮರದ ಆಯ್ಕೆ, ಲೇಥ್‌ನಲ್ಲಿ ಆಕಾರ, ಲಾಕ್ ಬಣ್ಣ ಮತ್ತು ಅಂತಿಮ ಪಾಲಿಶ್ ಹಂತಗಳನ್ನು ತೋರಿಸುತ್ತದೆ." else "Mock video player: shows wood selection, lathe shaping, lac dye application, and final polishing.")
            }
        }
    }
}

@Composable
private fun AddToyScreen(vm: AppViewModel, t: Txt, done: () -> Unit) {
    val scope = rememberCoroutineScope()
    var name by remember { mutableStateOf("") }
    var type by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }
    var image by remember { mutableStateOf("") }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri ?: return@rememberLauncherForActivityResult
        scope.launch { image = vm.compressImage(uri) }
    }
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item { Text(t.addToy, fontSize = 26.sp, fontWeight = FontWeight.Bold) }
        item { if (image.isNotBlank()) AsyncImage(model = image, contentDescription = null, modifier = Modifier.fillMaxWidth().height(220.dp).clip(RoundedCornerShape(8.dp)), contentScale = ContentScale.Crop) }
        item { Button(onClick = { launcher.launch("image/*") }, modifier = Modifier.fillMaxWidth()) { Text("Choose image from gallery and compress") } }
        item { OutlinedTextField(name, { name = it }, label = { Text("Toy name") }, modifier = Modifier.fillMaxWidth()) }
        item { OutlinedTextField(type, { type = it }, label = { Text("Category") }, modifier = Modifier.fillMaxWidth()) }
        item { OutlinedTextField(price, { price = it.filter { ch -> ch.isDigit() || ch == '.' } }, label = { Text("Price") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.fillMaxWidth()) }
        item { OutlinedTextField(desc, { desc = it }, label = { Text("Description") }, modifier = Modifier.fillMaxWidth(), minLines = 3) }
        item {
            Button(onClick = {
                vm.addToy(name, type, price.toDoubleOrNull() ?: 0.0, desc, image)
                done()
            }, modifier = Modifier.fillMaxWidth()) { Text(t.addToy) }
        }
    }
}

@Composable
private fun HeroCard(title: String, subtitle: String) {
    Card(shape = RoundedCornerShape(8.dp), colors = CardDefaults.cardColors(containerColor = Color.Transparent)) {
        Box(Modifier.fillMaxWidth().height(190.dp).background(Brush.linearGradient(listOf(PrideRed, ToyYellow, LacGreen))).padding(18.dp)) {
            Column(Modifier.align(Alignment.CenterStart)) {
                Text(title, color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Text(subtitle, color = WoodBrown, fontWeight = FontWeight.SemiBold)
            }
            Canvas(Modifier.align(Alignment.BottomEnd).size(110.dp)) {
                drawCircle(ToyYellow, size.minDimension / 2)
                drawCircle(LacGreen, size.minDimension / 3, center = Offset(size.width * .55f, size.height * .52f))
                drawCircle(PrideRed, size.minDimension / 6, center = Offset(size.width * .38f, size.height * .42f))
            }
        }
    }
}

@Composable
private fun PrideCard(horizontal: Alignment.Horizontal = Alignment.Start, content: @Composable ColumnScope.() -> Unit) {
    Card(shape = RoundedCornerShape(8.dp), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(2.dp)) {
        Column(Modifier.fillMaxWidth().padding(16.dp), horizontalAlignment = horizontal, verticalArrangement = Arrangement.spacedBy(4.dp), content = content)
    }
}

@Composable
private fun ToyGridCard(vm: AppViewModel, toy: Toy, kn: Boolean, onClick: (Toy) -> Unit) {
    Card(Modifier.clickable { onClick(toy) }, shape = RoundedCornerShape(8.dp)) {
        Column {
            ToyImage(toy, Modifier.fillMaxWidth().height(132.dp))
            Column(Modifier.padding(10.dp)) {
                Text(if (kn) toy.toyNameKannada else toy.toyName, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(vm.price(toy.price), color = PrideRed)
            }
        }
    }
}

@Composable
private fun ToyMiniCard(vm: AppViewModel, toy: Toy, kn: Boolean) {
    PrideCard {
        ToyImage(toy, Modifier.size(150.dp, 100.dp).clip(RoundedCornerShape(8.dp)))
        Text(if (kn) toy.toyNameKannada else toy.toyName, fontWeight = FontWeight.Bold)
        Text(vm.price(toy.price), color = PrideRed)
    }
}

@Composable
private fun ToyWideCard(vm: AppViewModel, toy: Toy, kn: Boolean, onClick: () -> Unit) {
    PrideCard {
        Row(Modifier.clickable { onClick() }, verticalAlignment = Alignment.CenterVertically) {
            ToyImage(toy, Modifier.size(90.dp).clip(RoundedCornerShape(8.dp)))
            Column(Modifier.padding(start = 12.dp).weight(1f)) {
                Text(if (kn) toy.toyNameKannada else toy.toyName, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text("${toy.toyType} • ${vm.price(toy.price)}", color = LightBrown)
                Text("ID: ${toy.toyId}", color = PrideRed)
            }
        }
    }
}

@Composable
private fun ToyImage(toy: Toy, modifier: Modifier) {
    if (toy.imageUri.isBlank()) {
        Box(modifier.background(Brush.linearGradient(listOf(ToyYellow, LacGreen))), contentAlignment = Alignment.Center) {
            Text(toy.toyName.take(1), fontSize = 42.sp, fontWeight = FontWeight.Black, color = WoodBrown)
        }
    } else {
        AsyncImage(model = toy.imageUri, contentDescription = toy.toyName, modifier = modifier, contentScale = ContentScale.Crop)
    }
}

@Composable
private fun StepCard(step: EducationalContent, kn: Boolean, onVideo: (String) -> Unit) {
    PrideCard {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(44.dp).clip(CircleShape).background(PrideRed), contentAlignment = Alignment.Center) { Text("${step.stepNumber}", color = Color.White, fontWeight = FontWeight.Bold) }
            Column(Modifier.padding(start = 12.dp).weight(1f)) {
                Text(if (kn) step.titleKannada else step.title, fontWeight = FontWeight.Bold)
                Text(if (kn) step.descriptionKannada else step.description, color = LightBrown)
            }
            IconButton(onClick = { onVideo(step.title) }) { Icon(Icons.Default.PlayArrow, null) }
        }
    }
}

@Composable
private fun WorkshopCard(workshop: Workshop, kn: Boolean, onClick: (Workshop) -> Unit) {
    PrideCard {
        Row(Modifier.clickable { onClick(workshop) }, verticalAlignment = Alignment.CenterVertically) {
            Avatar(workshop.workshopName, 56)
            Column(Modifier.padding(start = 12.dp).weight(1f)) {
                Text(if (kn) workshop.workshopNameKannada else workshop.workshopName, fontWeight = FontWeight.Bold)
                Text(workshop.address, color = LightBrown, maxLines = 2)
                Text("${workshop.latitude}, ${workshop.longitude}", color = LacGreen)
            }
        }
    }
}

@Composable
private fun ArtisanCard(artisan: Artisan, kn: Boolean, onClick: () -> Unit) {
    PrideCard {
        Row(Modifier.clickable { onClick() }, verticalAlignment = Alignment.CenterVertically) {
            Avatar(artisan.artisanName, 64)
            Column(Modifier.padding(start = 12.dp).weight(1f)) {
                Text(if (kn) artisan.artisanNameKannada else artisan.artisanName, fontWeight = FontWeight.Bold)
                Text("${artisan.experience}+ years • ${artisan.specialization}", color = LightBrown)
            }
        }
    }
}

@Composable
private fun Avatar(text: String, size: Int) {
    Box(Modifier.size(size.dp).clip(CircleShape).background(ToyYellow), contentAlignment = Alignment.Center) {
        Text(text.take(1), fontSize = (size / 2).sp, fontWeight = FontWeight.Black, color = WoodBrown)
    }
}

@Composable
private fun HistoryRow(history: VerificationHistory) {
    PrideCard {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(if (history.isValid) Icons.Default.CheckCircle else Icons.Default.Warning, null, tint = if (history.isValid) LacGreen else PrideRed)
            Column(Modifier.padding(start = 10.dp)) {
                Text("ID: ${history.toyId}", fontWeight = FontWeight.Bold)
                Text(history.toyName, color = LightBrown)
            }
        }
    }
}

@Composable
private fun ShareButton(text: String) {
    val context = LocalContext.current
    Button(onClick = { share(context, text) }) { Icon(Icons.Default.Share, null) }
}

private fun share(context: android.content.Context, text: String) {
    val intent = Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, text)
    context.startActivity(Intent.createChooser(intent, "Share"))
}
