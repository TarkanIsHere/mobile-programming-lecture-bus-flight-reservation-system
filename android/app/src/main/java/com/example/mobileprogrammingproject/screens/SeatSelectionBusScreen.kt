package com.example.mobileprogrammingproject.screens

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.viewmodel.compose.viewModel

import com.example.mobileprogrammingproject.models.SeatSelectionViewModel
import com.example.mobileprogrammingproject.utils.CurrentUser


@Composable
fun SeatSelectionBusScreen(
    busId: Long,
    capacity: Int,
    seatType: String,
    date: String,
    viewModel: SeatSelectionViewModel = viewModel()
) {
    val backendReserved = viewModel.reservedSeats
    val localReserved = remember { mutableStateListOf<String>() }

    val allReservedSeats = remember(backendReserved, localReserved) {
        (backendReserved + localReserved).distinct()
    }

    var showSuccess by remember { mutableStateOf(false) }
    var showError by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.loadReservedSeats(busId, date)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {

        Text(
            text = "Otobüs Koltuk Seçimi",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))
        Log.e("SEAT_DEBUG", "IN UI = $allReservedSeats")

        BusSeatGrid(
            capacity = capacity,
            seatType = seatType,
            reservedSeats = allReservedSeats,
            onSeatClick = { seat ->

                if (allReservedSeats.contains(seat)) return@BusSeatGrid

                localReserved.add(seat) //  ANINDA KİLİT

                val userId = CurrentUser.userId ?: return@BusSeatGrid

                viewModel.reserveSeat(
                    busId = busId,
                    seat = seat,
                    userId = userId,
                    date = date,
                    onSuccess = {
                        showSuccess = true
                        viewModel.loadReservedSeats(busId, date)
                    },
                    onError = {
                        localReserved.remove(seat) // rollback
                        showError = true
                    }
                )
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




@Composable
fun BusSeatGrid(
    capacity: Int,
    seatType: String,
    reservedSeats: List<String>,
    onSeatClick: (String) -> Unit
) {
    val seatsPerRow = if (seatType == "2+1") 3 else 4
    val rows = (capacity + seatsPerRow - 1) / seatsPerRow

    val normalizedReserved = reservedSeats.map {
        it.replace(" ", "").uppercase().trim()
    }

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        for (row in 1..rows) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                for (col in 0 until seatsPerRow) {
                    val index = (row - 1) * seatsPerRow + col + 1
                    if (index > capacity) break

                    val seat = busSeatLabel(index, seatType)
                        .replace(" ", "")
                        .uppercase()
                        .trim()

                    val isReserved = normalizedReserved.contains(seat)

                    SeatBox(
                        label = seat,
                        isReserved = isReserved,
                        onClick = { onSeatClick(seat) }
                    )

                    if ((seatType == "2+1" && col == 1) ||
                        (seatType == "2+2" && col == 1)
                    ) {
                        Spacer(modifier = Modifier.width(16.dp))
                    }
                }
            }
        }
    }
}




fun busSeatLabel(index: Int, seatType: String): String {
    val letters =
        if (seatType == "2+1") listOf("A", "B", "C")
        else listOf("A", "B", "C", "D")

    val row = (index - 1) / letters.size + 1
    val col = (index - 1) % letters.size

    return "$row${letters[col]}"
}




@Composable
fun SeatGrid(
    capacity: Int,
    seatType: String,
    reservedSeats: List<String?>,
    onSeatClick: (String) -> Unit
) {
    //  NULL ve boşluk temizliği
    val normalizedReserved = reservedSeats
        .filterNotNull()
        .map { it.trim().uppercase() }

    val seatsPerRow = if (seatType == "2+1") 3 else 4
    val rows = (capacity + seatsPerRow - 1) / seatsPerRow

    Column {
        for (row in 1..rows) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                for (col in 0 until seatsPerRow) {

                    val index = (row - 1) * seatsPerRow + col + 1
                    if (index > capacity) break

                    val seatLabel = seatLabel(index, seatType)
                        ?.trim()
                        ?.uppercase()
                        ?: ""

                    val reserved = normalizedReserved.contains(seatLabel)

                    SeatBox(
                        label = seatLabel,
                        isReserved = reserved,
                        onClick = { onSeatClick(seatLabel) }
                    )
                }
            }
        }
    }
}





fun seatLabel(index: Int, seatType: String): String {
    val letters = if (seatType == "2+1") listOf("A", "B", "C") else listOf("A", "B", "C", "D")
    val perRow = letters.size

    val row = (index - 1) / perRow + 1
    val col = (index - 1) % perRow

    return "$row${letters[col]}"
}


@Composable
fun SeatBox(
    label: String,
    isReserved: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(50.dp)
            .padding(4.dp)
            .background(
                color = if (isReserved) Color(0xFFE53935) else Color(0xFF4CAF50),
                shape = RoundedCornerShape(8.dp)
            )
            .clickable(enabled = !isReserved) { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(label, color = Color.White)
    }
}
