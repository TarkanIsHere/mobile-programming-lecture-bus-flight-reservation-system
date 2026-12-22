package com.example.mobileprogrammingproject.screens

import android.content.res.Configuration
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.mobileprogrammingproject.models.BusViewModel
import com.example.mobileprogrammingproject.models.FlightViewModel



@Composable
fun ResultsScreen(
    mode: String,
    navController: NavController,
    busViewModel: BusViewModel = viewModel(),
    flightViewModel: FlightViewModel = viewModel()
) {
    LaunchedEffect(mode) {
        if (mode == "bus") busViewModel.loadBusList()
        if (mode == "flight") flightViewModel.loadFlights()
    }

    val busList = busViewModel.busList.value
    val flightList = flightViewModel.flights.value

    val configuration = LocalConfiguration.current
    val isLandscape =
        configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = if (mode == "bus") "Otobüs Sonuçları" else "Uçuş Sonuçları",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(16.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            userScrollEnabled = isLandscape
        ) {

            // ---------------------
            // BUS MODE
            // ---------------------
            if (mode == "bus") {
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
                            navController.navigate("seatSelectionBus/${bus.id}")
                        }
                    )
                }
            }

            // ---------------------
            // FLIGHT MODE
            // ---------------------
            if (mode == "flight") {
                items(flightList) { flight ->

                    TripCard(
                        mode = "flight",
                        from = flight.departure_city,
                        to = flight.arrival_city,
                        company = "Flight",
                        price = flight.price ?: 0,
                        duration = flight.trip_duration ?: "Bilinmiyor",
                        seatType = flight.seat_type ?: "Economy",
                        capacity = flight.capacity,
                        date = flight.date ?: "",
                        departure = flight.departure_time ?: "",
                        arrival = flight.arrival_time ?: "",
                        onClick = {
                            navController.navigate("seatSelectionFlight/${flight.flight_id}")
                        }
                    )
                }
            }
        }
    }
}




@Composable
fun TripCard(
    mode: String,
    from: String,
    to: String,
    company: String?,
    price: Int,
    duration: String,
    seatType: String,
    capacity: Int,
    date: String,
    departure: String,
    arrival: String,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable { onClick() }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            // ÜST SATIR: ikon + şirket adı + fiyat
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = if (mode == "bus") Icons.Default.DirectionsBus else Icons.Default.Flight,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(26.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    if (company != null) {
                        Text(
                            company,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                Text(
                    "${price} TL",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(Modifier.height(12.dp))

            // NEREDEN → NEREYE
            Text(
                "$from → $to",
                fontSize = 17.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(Modifier.height(6.dp))

            // TARİH + SAATLER
            Text(
                "$date • $departure → $arrival",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )

            Spacer(Modifier.height(12.dp))

            // ALT BİLGİLER
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                InfoChip(seatType)
                InfoChip("Kapasite: $capacity")
                InfoChip(duration)
            }
        }
    }
}

@Composable
fun InfoChip(text: String) {
    Box(
        modifier = Modifier
            .background(
                MaterialTheme.colorScheme.secondaryContainer,
                RoundedCornerShape(8.dp)
            )
            .padding(horizontal = 10.dp, vertical = 5.dp)
    ) {
        Text(
            text,
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSecondaryContainer
        )
    }
}
