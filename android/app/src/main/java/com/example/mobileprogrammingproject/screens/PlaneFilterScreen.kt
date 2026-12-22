package com.example.mobileprogrammingproject.screens

import androidx.compose.foundation.layout.Arrangement
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale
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
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.mobileprogrammingproject.models.FlightViewModel

// Eğer FlightCard compose bileşeni ayrı bir dosyadaysa:

// Eğer ViewMo







@Composable
fun FlightResultsScreen(
    from: String,
    to: String,
    date: String,
    navController: NavController,
    flightViewModel: FlightViewModel = viewModel()
) {
    LaunchedEffect(Unit) {
        flightViewModel.searchFlights(from, to, date)
    }

    val flights = flightViewModel.flights.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Uçuş Sonuçları",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {

            items(flights) { flight ->

                TripCard(
                    mode = "flight",
                    from = flight.departure_city,
                    to = flight.arrival_city,
                    company = flight.company_logo_url,
                    price = flight.price ?: 0,
                    duration = flight.trip_duration ?: "Bilinmiyor",
                    seatType = flight.seat_type ?: "Economy",
                    capacity = flight.capacity,
                    date = flight.date ?: "",
                    departure = flight.departure_time ?: "",
                    arrival = flight.arrival_time ?: "",
                    onClick = {
                        navController.navigate(
                            "flightSeat/${flight.flight_id}/${flight.capacity}/${flight.date}"
                        )                    }
                )
            }
        }
    }
}
