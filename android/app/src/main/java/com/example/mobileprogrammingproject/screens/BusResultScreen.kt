package com.example.mobileprogrammingproject.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.mobileprogrammingproject.models.BusViewModel

@Composable
fun BusResultsScreen(
    from: String,
    to: String,
    date: String,
    navController: NavController,
    busViewModel: BusViewModel = viewModel()
) {
    LaunchedEffect(Unit) {
        busViewModel.searchBus(from, to, date)
    }

    val busList = busViewModel.busList.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Otobüs Sonuçları",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {

            items(busList) { bus ->

                TripCard(
                    mode = "bus",
                    from = bus.departure_city,
                    to = bus.arrival_city,
                    company = bus.company_name,
                    price = bus.price ?: 0,
                    duration = bus.trip_duration ?: "Bilinmiyor",
                    seatType = bus.seat_type ?: "2+1",
                    capacity = bus.capacity,
                    date = bus.date ?: "",
                    departure = bus.departure_time ?: "",
                    arrival = bus.arrival_time ?: "",
                    onClick = {
                        navController.navigate(
                            "seatSelectionBus/${bus.id}/${bus.capacity}/${bus.seat_type}/${date}"
                        )
                    }
                )
            }
        }
    }
}
