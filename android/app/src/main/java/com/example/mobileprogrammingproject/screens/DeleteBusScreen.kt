package com.example.mobileprogrammingproject.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mobileprogrammingproject.models.DeleteBusViewModel
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController

import com.example.mobileprogrammingproject.entities.Bus

@Composable
fun DeleteBusScreen(
    navController: NavController,
    viewModel: DeleteBusViewModel = viewModel()
) {
    val busList by viewModel.busList.collectAsState()

    LaunchedEffect(Unit) { viewModel.loadBusList() }

    Column(Modifier.fillMaxSize().padding(16.dp)) {

        Text("Otobüs Seferleri", style = MaterialTheme.typography.headlineSmall)

        Spacer(Modifier.height(16.dp))

        LazyColumn {
            items(busList) { bus ->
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
                            Text("${bus.departure_city} → ${bus.arrival_city}")
                            Text("Firma: ${bus.company_name}")
                            Text("Saat: ${bus.departure_time}")
                        }

                        Button(
                            onClick = { viewModel.deleteBus(bus.id) }
                        ) {
                            Text("Sil")
                        }
                    }
                }
            }
        }
    }
}
