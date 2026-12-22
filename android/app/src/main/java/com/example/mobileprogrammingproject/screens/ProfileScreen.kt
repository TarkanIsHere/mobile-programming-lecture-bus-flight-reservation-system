package com.example.mobileprogrammingproject.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.EventSeat
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mobileprogrammingproject.models.ReservationViewModel
import com.example.mobileprogrammingproject.models.FlightReservationViewModel
import com.example.mobileprogrammingproject.utils.CurrentUser

import android.content.Context
import android.content.Intent
import com.example.mobileprogrammingproject.entities.Reservation

import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Logout
import androidx.compose.ui.platform.LocalContext
import com.example.mobileprogrammingproject.entities.FlightReservation
import androidx.navigation.NavHostController

@Composable
fun ProfileScreen(
    reservationViewModel: ReservationViewModel = viewModel(),
    flightViewModel: FlightReservationViewModel = viewModel(),
    navController: NavHostController? = null
) {
    val userId = CurrentUser.userId ?: 0L

    val busReservations by reservationViewModel.myReservations
    val flightReservations by flightViewModel.myFlights

    val context = LocalContext.current

    LaunchedEffect(Unit) {
        reservationViewModel.loadReservations(userId)
        flightViewModel.loadUserFlights(userId)
    }

    val primaryGradient = Brush.horizontalGradient(
        listOf(
            MaterialTheme.colorScheme.primary,
            MaterialTheme.colorScheme.primary.copy(alpha = 0.85f)
        )
    )

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {


            // ============================
            //  HESAP BİLGİLERİ KARTI
            // ============================
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(8.dp, RoundedCornerShape(20.dp)),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(0.dp)
                ) {
                    Column(Modifier.padding(20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            GradientText(
                                text = "Hesap Bilgileri",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Bold
                                ),
                                gradient = primaryGradient
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Kullanıcı ID: $userId , Kullanıcı Adı: ${CurrentUser.username}",
                                fontSize = 14.sp,
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                            )
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            GradientIcon(
                                imageVector = Icons.Default.Person,
                                modifier = Modifier.size(40.dp),
                                gradient = primaryGradient
                            )
                            IconButton(
                                onClick = {
                                    CurrentUser.userId = null
                                    CurrentUser.username = null
                                    navController?.navigate("login") {
                                        popUpTo("home") { inclusive = true }
                                        popUpTo("profile") { inclusive = true }
                                    }
                                },
                                modifier = Modifier.size(40.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Logout,
                                    contentDescription = "Çıkış Yap",
                                    tint = Color(0xFFE53935),
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }
                    }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            // ============================
            //  BAŞLIK
            // ============================
            item {
                GradientText(
                    text = "Seyahatlerim",
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    gradient = primaryGradient
                )
                Spacer(modifier = Modifier.height(12.dp))
            }

            // ============================
            //  OTOBÜS BAŞLIK
            // ============================
            if (busReservations.isNotEmpty()) {
                item {
                    Text(
                        text = "🚌 Otobüs Rezervasyonları",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }

                // ============================
                // OTOBÜS ITEM'LERİ
                // ============================
                items(busReservations) { res ->
                    ModernReservationCard(
                        title = "Otobüs Bileti",
                        busId = res.id,
                        seat = res.seat_number,
                        date = res.date ?: "Bilinmiyor",
                        onShare = { shareBusTicket(context, res) },
                        onCancel = {
                            reservationViewModel.cancelReservation(
                                res.id,
                                onSuccess = {},
                                onError = {}
                            )
                        },
                        isBus = true,
                        primaryGradient = primaryGradient
                    )
                }
            } else {
                item {
                    EmptyStateCard(
                        text = "Henüz otobüs rezervasyonunuz yok",
                        primaryGradient = primaryGradient
                    )
                }
            }

            // ============================
            //  UÇAK BAŞLIK
            // ============================
            if (flightReservations.isNotEmpty()) {
                item {
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "✈️ Uçak Rezervasyonları",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }

                // ============================
                //  UÇAK ITEM'LERİ
                // ============================
                items(flightReservations) { f ->
                    ModernReservationCard(
                        title = "Uçak Bileti",
                        flightId = f.flightId,
                        seat = f.seatNumber,
                        date = f.date ?: "Bilinmiyor",
                        onShare = { shareFlightTicket(context, f) },
                        onCancel = {
                            flightViewModel.cancelFlight(
                                f.id,
                                onSuccess = {},
                                onError = {}
                            )
                        },
                        isBus = false,
                        primaryGradient = primaryGradient
                    )
                }
            } else {
                item {
                    EmptyStateCard(
                        text = "Henüz uçak rezervasyonunuz yok",
                        primaryGradient = primaryGradient
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(30.dp)) }
        }
    }
}

@Composable
fun ModernReservationCard(
    title: String,
    busId: Long = 0,
    flightId: Long = 0,
    seat: String,
    date: String,
    onShare: () -> Unit,
    onCancel: () -> Unit,
    isBus: Boolean,
    primaryGradient: Brush
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(6.dp, RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(Modifier.padding(16.dp)) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                GradientText(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    gradient = primaryGradient
                )

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Share,
                        contentDescription = "Paylaş",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .size(22.dp)
                            .clickable { onShare() }
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Text(
                        text = "İptal",
                        color = Color(0xFFE53935),
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 13.sp,
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { onCancel() }
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                ReservationInfoItem(
                    label = if (isBus) "Rezervasyon ID" else "Flight ID",
                    value = if (isBus) busId.toString() else flightId.toString(),
                    modifier = Modifier.weight(1f)
                )
                ReservationInfoItem(
                    label = "Koltuk",
                    value = seat,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(Modifier.height(8.dp))

            ReservationInfoItem(
                label = "Tarih",
                value = date,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}


@Composable
fun ReservationInfoItem(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = label,
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = value,
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onBackground,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun EmptyStateCard(
    text: String,
    primaryGradient: Brush
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
            contentAlignment = Alignment.Center
        ) {
            GradientText(
                text = text,
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                ),
                gradient = primaryGradient
            )
        }
    }
}

fun shareBusTicket(
    context: Context,
    res: Reservation
) {
    val message = """
        🎟️ Otobüs Bileti

        🚌 Rezervasyon ID: ${res.id}
        💺 Koltuk: ${res.seat_number}
        📅 Tarih: ${res.date ?: "Bilinmiyor"}

        Keyifli yolculuklar!
    """.trimIndent()

    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, message)
    }

    context.startActivity(
        Intent.createChooser(intent, "Bileti paylaş")
    )
}

fun shareFlightTicket(
    context: Context,
    f: FlightReservation
) {
    val message = """
        ✈️ Uçak Bileti

        ✈️ Flight ID: ${f.flightId}
        💺 Koltuk: ${f.seatNumber}
        📅 Tarih: ${f.date ?: "Bilinmiyor"}

        İyi uçuşlar!
    """.trimIndent()

    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, message)
    }

    context.startActivity(
        Intent.createChooser(intent, "Bileti paylaş")
    )
}
