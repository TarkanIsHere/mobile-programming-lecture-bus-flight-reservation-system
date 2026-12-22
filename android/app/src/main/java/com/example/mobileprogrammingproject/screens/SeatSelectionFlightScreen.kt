package com.example.mobileprogrammingproject.screens

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mobileprogrammingproject.models.FlightReservationViewModel
import com.example.mobileprogrammingproject.models.FlightSeatViewModel
import com.example.mobileprogrammingproject.utils.CurrentUser

// *********************************************************
//  ANA EKRAN — KOLTUK SEÇİMİ (DİNAMİK KAPASİTE)
// *********************************************************
@Composable
fun SeatSelectionFlightScreen(
    flightId: Long,
    capacity: Int,
    flightDate: String,
    viewModel: FlightSeatViewModel
) {
    val backendReserved = viewModel.reservedSeats
    val localReserved = remember { mutableStateListOf<String>() }

    val allReservedSeats = remember(backendReserved, localReserved) {
        buildList {
            addAll(backendReserved)
            addAll(localReserved)
        }.map { it.trim().uppercase() }
    }

    var showSuccess by remember { mutableStateOf(false) }
    var showError by remember { mutableStateOf(false) }

    //  EKRAN AÇILINCA BACKEND'DEN ÇEK
    LaunchedEffect(Unit) {
        viewModel.loadReservedSeatsF(flightId, flightDate)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {

        Text(
            text = "Uçak Koltuk Seçimi",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        FlightSeatGrid(
            capacity = capacity,
            reservedSeats = allReservedSeats,
            onSeatClick = { seat ->

                // ❌ ZATEN DOLUYSA HİÇBİR ŞEY YAPMA
                if (allReservedSeats.contains(seat)) return@FlightSeatGrid

                localReserved.add(seat) //  ANINDA KİLİTLE

                val userId = CurrentUser.userId ?: return@FlightSeatGrid

                viewModel.reserveSeat(
                    flightId = flightId,
                    seat = seat,
                    userId = userId,
                    date = flightDate,
                    onSuccess = {
                        showSuccess = true
                        viewModel.loadReservedSeatsF(flightId, flightDate)
                    },
                    onError = {
                        localReserved.remove(seat) // rollback
                        showError = true
                    }
                )

                Log.d("FLIGHT_DEBUG", "Seat clicked: $seat")
            }
        )
    }

    if (showSuccess) {
        AlertDialog(
            onDismissRequest = { showSuccess = false },
            confirmButton = {
                TextButton(onClick = { showSuccess = false }) {
                    Text("Tamam")
                }
            },
            title = { Text("Başarılı") },
            text = { Text("Koltuk başarıyla rezerve edildi!") }
        )
    }

    if (showError) {
        AlertDialog(
            onDismissRequest = { showError = false },
            confirmButton = {
                TextButton(onClick = { showError = false }) {
                    Text("Kapat")
                }
            },
            title = { Text("Hata") },
            text = { Text("Bu koltuk zaten dolu!") }
        )
    }
}






// *********************************************************
//  KOLTUK GRID — 3+3 + KORİDOR
// *********************************************************
@Composable
fun SeatGrid(
    capacity: Int,
    seatsPerRow: Int,
    reservedSeats: List<String>,
    onSeatClick: (String) -> Unit
) {
    val rows = (capacity + seatsPerRow - 1) / seatsPerRow
    val cleanedReserved = reservedSeats
        .filterNotNull()
        .map { it.trim().uppercase() }

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {

        for (row in 1..rows) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                for (col in 0 until seatsPerRow) {

                    val index = (row - 1) * seatsPerRow + col + 1
                    if (index > capacity) break

                    val seat = flightSeatLabel(index)
                    val isReserved = cleanedReserved.contains(seat)

                    SeatBox1(
                        label = seat,
                        isReserved = isReserved,
                        onClick = { onSeatClick(seat) }
                    )

                    // ✈️ KORİDOR BOŞLUĞU (C | D)
                    if (col == 2) {
                        Spacer(modifier = Modifier.width(24.dp))
                    } else {
                        Spacer(modifier = Modifier.width(8.dp))
                    }
                }
            }
        }
    }
}


// *********************************************************
//  KOLTUK LABEL (1A, 1B, 1C, 1D, 1E, 1F)
// *********************************************************
fun flightSeatLabel(index: Int): String {
    val letters = "ABCDEF"
    val row = (index - 1) / 6 + 1
    val col = (index - 1) % 6
    return "$row${letters[col]}"
}


// *********************************************************
//  TEK KOLTUK KUTUSU
// *********************************************************
@Composable
fun SeatBox1(
    label: String,
    isReserved: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(48.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(
                if (isReserved)
                    MaterialTheme.colorScheme.error
                else
                    MaterialTheme.colorScheme.primary
            )
            .clickable(enabled = !isReserved) { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            color = MaterialTheme.colorScheme.onPrimary,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp
        )
    }
}


@Composable
fun FlightSeatGrid(
    capacity: Int,
    reservedSeats: List<String>,
    onSeatClick: (String) -> Unit
) {
    val seatsPerRow = 6
    val rows = (capacity + seatsPerRow - 1) / seatsPerRow

    //  BACKEND + LOCAL NORMALIZE
    val normalizedReserved = reservedSeats.map {
        it.trim().uppercase()
    }

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        for (row in 1..rows) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                for (col in 0 until seatsPerRow) {

                    val index = (row - 1) * seatsPerRow + col + 1
                    if (index > capacity) break

                    val seat = flightSeatLabel(index)
                        .trim()
                        .uppercase()

                    val isReserved = normalizedReserved.contains(seat)

                    SeatBox1(
                        label = seat,
                        isReserved = isReserved,
                        onClick = { onSeatClick(seat) }
                    )

                    // ✈️ KORİDOR (ABC | DEF)
                    if (col == 2) {
                        Spacer(modifier = Modifier.width(24.dp))
                    } else {
                        Spacer(modifier = Modifier.width(8.dp))
                    }
                }
            }
        }
    }
}
