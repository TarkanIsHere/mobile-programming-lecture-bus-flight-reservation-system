package com.example.mobileprogrammingproject.screens

import androidx.compose.runtime.Composable
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mobileprogrammingproject.entities.AddBusRequest

import com.example.mobileprogrammingproject.models.AddBusViewModel




@Composable
fun AddBusScreen(
    navController: NavController,
    viewModel: AddBusViewModel = viewModel()
) {
    var departureCity by remember { mutableStateOf("") }
    var arrivalCity by remember { mutableStateOf("") }
    var companyName by remember { mutableStateOf("") }
    var capacity by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var tripDuration by remember { mutableStateOf("") }
    var seatType by remember { mutableStateOf("") }
    var companyLogo by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var departureTime by remember { mutableStateOf("") }
    var arrivalTime by remember { mutableStateOf("") }

    val context = LocalContext.current

    Scaffold(
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .background(MaterialTheme.colorScheme.background)
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.primary),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "Sefer Ekle",
                        color = MaterialTheme.colorScheme.onPrimary,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        modifier = Modifier.clickable {
                            val request = AddBusRequest(
                                departure_city = departureCity,
                                arrival_city = arrivalCity,
                                company_name = companyName,
                                capacity = capacity.toInt(),
                                price = price.toInt(),
                                trip_duration = tripDuration,
                                seat_type = seatType,
                                company_logo_url = companyLogo,
                                date = date,
                                departure_time = departureTime,
                                arrival_time = arrivalTime
                            )
                            viewModel.addBus(request)
                        }
                    )
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp)
                .verticalScroll(rememberScrollState())
        ) {

            Text(
                text = "Otobüs Seferi Ekle",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                fontSize = 28.sp
            )

            Spacer(Modifier.height(24.dp))

            CustomTextField(
                value = departureCity,
                onValueChange = { departureCity = it },
                label = "Kalkış Şehri"
            )

            CustomTextField(
                value = arrivalCity,
                onValueChange = { arrivalCity = it },
                label = "Varış Şehri"
            )

            CustomTextField(
                value = companyName,
                onValueChange = { companyName = it },
                label = "Firma Adı"
            )

            CustomTextField(
                value = capacity,
                onValueChange = { capacity = it },
                label = "Kapasite",
                keyboardType = KeyboardType.Number
            )

            CustomTextField(
                value = price,
                onValueChange = { price = it },
                label = "Fiyat",
                keyboardType = KeyboardType.Number
            )

            CustomTextField(
                value = tripDuration,
                onValueChange = { tripDuration = it },
                label = "Süre (ör: 7s 30dk)"
            )

            CustomTextField(
                value = seatType,
                onValueChange = { seatType = it },
                label = "Koltuk Tipi (2+1, 2+2)"
            )

            CustomTextField(
                value = companyLogo,
                onValueChange = { companyLogo = it },
                label = "Logo URL"
            )

            CustomTextField(
                value = date,
                onValueChange = { date = it },
                label = "Tarih (YYYY-MM-DD)"
            )

            CustomTextField(
                value = departureTime,
                onValueChange = { departureTime = it },
                label = "Kalkış Saati (HH:MM:SS)"
            )

            CustomTextField(
                value = arrivalTime,
                onValueChange = { arrivalTime = it },
                label = "Varış Saati (HH:MM:SS)"
            )

            Spacer(Modifier.height(24.dp))

            if (viewModel.addState) {
                LaunchedEffect(Unit) {
                    Toast.makeText(context, "Otobüs seferi eklendi!", Toast.LENGTH_SHORT).show()
                    navController.popBackStack()
                }
            }
        }
    }
}
