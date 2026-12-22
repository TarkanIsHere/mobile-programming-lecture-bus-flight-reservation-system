package com.example.mobileprogrammingproject.screens

import android.content.res.Configuration
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.mobileprogrammingproject.models.BusViewModel
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlin.collections.contains


@Composable
fun HomeScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        TransportHomeContent(navController)
    }
}



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransportHomeContent(navController: NavController) {

    val cityList = listOf("İstanbul", "Ankara", "İzmir", "Bursa", "Edirne", "Kayseri")

    var selectedTab by rememberSaveable { mutableStateOf("bus") }

    var fromCity by rememberSaveable { mutableStateOf("İstanbul") }
    var toCity by rememberSaveable { mutableStateOf("Ankara") }

    var showCityPicker by rememberSaveable { mutableStateOf(false) }
    var cityPickerTarget by rememberSaveable { mutableStateOf("from") }

    var selectedDate by rememberSaveable { mutableStateOf("Tarih Seçilmedi") }
    var showDatePicker by rememberSaveable { mutableStateOf(false) }

    val datePickerState = rememberDatePickerState()

    val configuration = LocalConfiguration.current
    val isLandscape =
        configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    /* ================= HEADER ================= */
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.primary)
            .padding(bottom = 24.dp, top = 40.dp)
    ) {

        Spacer(Modifier.height(16.dp))

        // ================= TAB BAR =================
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .clip(RoundedCornerShape(50))
                .background(MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.15f))
                .padding(4.dp)
        ) {

            // BUS TAB
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(40))
                    .background(
                        if (selectedTab == "bus")
                            MaterialTheme.colorScheme.surface
                        else
                            Color.Transparent
                    )
                    .clickable { selectedTab = "bus" }
                    .padding(vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "Otobüs Bileti",
                    color =
                        if (selectedTab == "bus")
                            MaterialTheme.colorScheme.primary
                        else
                            MaterialTheme.colorScheme.onPrimary,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(Modifier.width(8.dp))

            // FLIGHT TAB
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(40))
                    .background(
                        if (selectedTab == "flight")
                            MaterialTheme.colorScheme.surface
                        else
                            Color.Transparent
                    )
                    .clickable { selectedTab = "flight" }
                    .padding(vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "Uçak Bileti",
                    color =
                        if (selectedTab == "flight")
                            MaterialTheme.colorScheme.primary
                        else
                            MaterialTheme.colorScheme.onPrimary,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }

    /* ================= TAB CONTENT ================= */

    if (selectedTab == "flight") {
        PlaneFilterScreen(navController)
        return
    }

    /* ================= OTOBÜS CONTENT ================= */

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .then(
                if (isLandscape) {
                    Modifier.verticalScroll(rememberScrollState())
                } else {
                    Modifier
                }
            )
            .padding(horizontal = 16.dp, vertical = 16.dp)
    ) {

        // ================= NEREDEN - NEREYE KARTI =================
        Card(
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(0.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            modifier = Modifier
                .fillMaxWidth()
                .shadow(4.dp, RoundedCornerShape(16.dp))
        ) {
            Column(Modifier.padding(16.dp)) {

                // NEREDEN
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.background)
                        .clickable {
                            cityPickerTarget = "from"
                            showCityPicker = true
                        }
                        .padding(horizontal = 12.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Column {
                        Text(
                            "NEREDEN",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            fromCity,
                            fontSize = 16.sp,
                            color = MaterialTheme.colorScheme.onBackground,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                Spacer(Modifier.height(12.dp))

                // NEREYE
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.background)
                        .clickable {
                            cityPickerTarget = "to"
                            showCityPicker = true
                        }
                        .padding(horizontal = 12.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Column {
                        Text(
                            "NEREYE",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            toCity,
                            fontSize = 16.sp,
                            color = MaterialTheme.colorScheme.onBackground,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        // ================= TARİH KARTI =================
        Card(
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(0.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            modifier = Modifier
                .fillMaxWidth()
                .shadow(4.dp, RoundedCornerShape(16.dp))

        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(70.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.background)
                    .clickable { showDatePicker = true }
                    .padding(horizontal = 12.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Column {
                    Text(
                        "GİDİŞ TARİHİ",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        selectedDate,
                        fontSize = 16.sp,
                        color = MaterialTheme.colorScheme.onBackground,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        Spacer(Modifier.height(20.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.primary)
                .clickable {
                    val apiDate = convertDateToApiFormat(selectedDate)
                    navController.navigate("busResults/$fromCity/$toCity/$apiDate")
                },
            contentAlignment = Alignment.Center
        ) {
            Text(
                "Otobüs Bileti Bul",
                color = MaterialTheme.colorScheme.onPrimary,
                fontWeight = FontWeight.Bold
            )
        }
    }

    /* ================= CITY PICKER ================= */

    if (showCityPicker) {
        AlertDialog(
            onDismissRequest = { showCityPicker = false },
            title = { Text("Şehir Seç") },
            text = {
                Column {
                    cityList.forEach { city ->
                        Text(
                            text = city,
                            fontSize = 18.sp,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    if (cityPickerTarget == "from") fromCity = city else toCity = city
                                    showCityPicker = false
                                }
                                .padding(vertical = 8.dp)
                        )
                    }
                }
            },
            confirmButton = {}
        )
    }

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let {
                        selectedDate = formatDate(it)
                    }
                    showDatePicker = false
                }) { Text("Tamam") }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}




// -----------------------------
// TARİH FORMAT DÖNÜŞTÜRÜCÜ
// -----------------------------
fun convertDateToApiFormat(date: String): String {
    if (date.isBlank() || date == "Tarih Seçilmedi") return ""

    return try {
        val inFormatter = DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.ENGLISH)
        val outFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
        LocalDate.parse(date, inFormatter).format(outFormatter)
    } catch (e: Exception) {
        Log.e("DATE_ERR", "parse failed for '$date'")
        ""
    }
}



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaneFilterScreen(navController: NavController) {

    var fromCity by rememberSaveable { mutableStateOf("İstanbul") }
    var toCity by rememberSaveable { mutableStateOf("Ankara") }

    var showPicker by rememberSaveable { mutableStateOf(false) }
    var target by rememberSaveable { mutableStateOf("from") }

    val cityList = listOf(
        "İstanbul",
        "Ankara",
        "İzmir",
        "Antalya",
        "Kayseri",
        "Bursa",
        "Edirne"
    )

    var departureDate by rememberSaveable { mutableStateOf("Tarih Seçilmedi") }
    var showDeparturePicker by rememberSaveable { mutableStateOf(false) }
    val depState = rememberDatePickerState()

    val configuration = LocalConfiguration.current
    val isLandscape =
        configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .then(
                if (isLandscape) {
                    Modifier.verticalScroll(rememberScrollState())
                } else {
                    Modifier
                }
            )
            .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 80.dp)
    ) {

        // ================= NEREDEN - NEREYE KARTI =================
        Card(
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(0.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            modifier = Modifier
                .fillMaxWidth()
                .shadow(4.dp, RoundedCornerShape(16.dp))
        ) {
            Column(Modifier.padding(16.dp)) {

                // NEREDEN
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.background)
                        .clickable {
                            target = "from"
                            showPicker = true
                        }
                        .padding(horizontal = 12.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Column {
                        Text(
                            "NEREDEN",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            fromCity,
                            fontSize = 16.sp,
                            color = MaterialTheme.colorScheme.onBackground,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                Spacer(Modifier.height(12.dp))

                // NEREYE
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.background)
                        .clickable {
                            target = "to"
                            showPicker = true
                        }
                        .padding(horizontal = 12.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Column {
                        Text(
                            "NEREYE",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            toCity,
                            fontSize = 16.sp,
                            color = MaterialTheme.colorScheme.onBackground,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        // ================= TARİH KARTI =================
        Card(
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(0.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            modifier = Modifier
                .fillMaxWidth()
                .shadow(4.dp, RoundedCornerShape(16.dp))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(70.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.background)
                    .clickable { showDeparturePicker = true }
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Column {
                    Text(
                        "GİDİŞ TARİHİ",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        departureDate,
                        fontSize = 16.sp,
                        color = MaterialTheme.colorScheme.onBackground,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        Spacer(Modifier.height(20.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.primary)
                .clickable {
                    val apiDate = convertDateToApiFormat(departureDate)
                    navController.navigate("flightResults/$fromCity/$toCity/$apiDate")
                },
            contentAlignment = Alignment.Center
        ) {
            Text(
                "Uçuş Ara",
                color = MaterialTheme.colorScheme.onPrimary,
                fontWeight = FontWeight.Bold
            )
        }
    }

    // ================= CITY PICKER =================
    if (showPicker) {
        AlertDialog(
            onDismissRequest = { showPicker = false },
            title = { Text("Şehir Seç") },
            text = {
                Column {
                    cityList.forEach { city ->
                        Text(
                            text = city,
                            fontSize = 18.sp,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    if (target == "from") fromCity = city else toCity = city
                                    showPicker = false
                                }
                                .padding(vertical = 8.dp)
                        )
                    }
                }
            },
            confirmButton = {}
        )
    }

    // ================= DATE PICKER =================
    if (showDeparturePicker) {
        DatePickerDialog(
            onDismissRequest = { showDeparturePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    depState.selectedDateMillis?.let {
                        departureDate = formatDate(it)
                    }
                    showDeparturePicker = false
                }) { Text("Tamam") }
            }
        ) {
            DatePicker(state = depState)
        }
    }
}






fun convertFlightDate(date: String): String {
    if (date.isBlank() || date == "Tarih Seçiniz") return ""

    return try {
        val input = DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.ENGLISH)
        val output = DateTimeFormatter.ofPattern("yyyy-MM-dd")
        LocalDate.parse(date, input).format(output)
    } catch (e: Exception) {
        ""
    }
}

fun convertPlaneDate(date: String): String {
    return try {
        val input = DateTimeFormatter.ofPattern("dd MMMM yyyy")
        val output = DateTimeFormatter.ofPattern("yyyy-MM-dd")
        LocalDate.parse(date, input).format(output)
    } catch (e: Exception) {
        ""
    }
}



fun formatDate(millis: Long): String {
    return Instant.ofEpochMilli(millis)
        .atZone(ZoneId.systemDefault())
        .toLocalDate()
        .format(DateTimeFormatter.ofPattern("dd MMMM yyyy"))
}




/* ================= BOTTOM BAR ================= */

@Composable
fun AppleStyleBottomBar(navController: NavController) {

    val accent = MaterialTheme.colorScheme.primary
    val inactive = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)

    val currentRoute =
        navController.currentBackStackEntryAsState()
            .value?.destination?.route

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp)
            .shadow(6.dp, RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {

            BottomBarItem(
                icon = Icons.Default.Home,
                label = "Ana Sayfa",
                isSelected = currentRoute == "home",
                accent = accent,
                inactive = inactive,
                onClick = {
                    navController.navigate("home") {
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )

            BottomBarItem(
                icon = Icons.Default.Info,
                label = "Bilgi",
                isSelected = currentRoute == "info",
                accent = accent,
                inactive = inactive,
                onClick = {
                    navController.navigate("info") {
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )

            BottomBarItem(
                icon = Icons.Default.Person,
                label = "Profil",
                isSelected = currentRoute == "profile",
                accent = accent,
                inactive = inactive,
                onClick = {
                    navController.navigate("profile") {
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    }
}

@Composable
fun BottomBarItem(
    icon: ImageVector,
    label: String,
    isSelected: Boolean,
    accent: Color,
    inactive: Color,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 4.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            modifier = Modifier.size(24.dp),
            tint = if (isSelected) accent else inactive
        )

        Spacer(modifier = Modifier.height(2.dp))

        Text(
            text = label,
            fontSize = 10.sp,
            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
            color = if (isSelected) accent else inactive
        )
    }
}
