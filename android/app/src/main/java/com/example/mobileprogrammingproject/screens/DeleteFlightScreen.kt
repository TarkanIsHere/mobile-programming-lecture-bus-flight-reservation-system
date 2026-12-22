package com.example.mobileprogrammingproject.screens

import androidx.compose.runtime.Composable
import androidx.navigation.NavController

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

import com.example.mobileprogrammingproject.entities.Flight
import com.example.mobileprogrammingproject.models.DeleteFlightViewModel


@Composable
fun DeleteFlightScreen(
    navController: NavController,
    viewModel: DeleteFlightViewModel = viewModel()
) {
    val flightList by viewModel.flightList.collectAsState()

    LaunchedEffect(Unit) { viewModel.loadFlights() }

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("Uçak Seferleri", style = MaterialTheme.typography.headlineSmall)

        Spacer(Modifier.height(16.dp))

        LazyColumn {
            items(flightList) { flight ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                ) {
                    Row(
                        Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        Column {
                            Text("${flight.departure_city} → ${flight.arrival_city}")
                            Text("Fiyat: ${flight.price}₺")
                            Text("Saat: ${flight.departure_time}")
                        }

                        Button(onClick = { viewModel.deleteFlight(flight.flight_id) }) {
                            Text("Sil")
                        }
                    }
                }
            }
        }
    }
}
