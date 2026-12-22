package com.example.mobileprogrammingproject.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.mobileprogrammingproject.models.AddFlightViewModel
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mobileprogrammingproject.entities.AddFlightRequest





@Composable
fun AddFlightScreen(
    navController: NavController,
    viewModel: AddFlightViewModel = viewModel()
) {
    var departureCity by remember { mutableStateOf("") }
    var arrivalCity by remember { mutableStateOf("") }
    var capacity by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var tripDuration by remember { mutableStateOf("") }
    var seatType by remember { mutableStateOf("Economy") }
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
                            val request = AddFlightRequest(
                                departure_city = departureCity,
                                arrival_city = arrivalCity,
                                capacity = capacity.toInt(),
                                price = price.toInt(),
                                trip_duration = tripDuration,
                                seat_type = seatType,
                                company_logo_url = companyLogo,
                                date = date,
                                departure_time = departureTime,
                                arrival_time = arrivalTime
                            )
                            viewModel.addFlight(request)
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
                text = "Uçak Seferi Ekle",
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
                label = "Süre (ör: 1s 20dk)"
            )

            CustomTextField(
                value = seatType,
                onValueChange = { seatType = it },
                label = "Koltuk Tipi"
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
                    Toast.makeText(context, "Sefer başarıyla eklendi!", Toast.LENGTH_SHORT).show()
                    navController.popBackStack()
                }
            }
        }
    }
}

@Composable
fun CustomTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, fontSize = 14.sp) },
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.3f),
            focusedLabelColor = MaterialTheme.colorScheme.primary,
            unfocusedLabelColor = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
        ),
        textStyle = MaterialTheme.typography.bodyMedium
    )
}
