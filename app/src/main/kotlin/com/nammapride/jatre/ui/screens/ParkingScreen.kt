package com.nammapride.jatre.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nammapride.jatre.data.models.EmergencyContact
import com.nammapride.jatre.data.models.ParkingZone
import com.nammapride.jatre.data.repository.JatreRepository
import com.nammapride.jatre.ui.components.JatreBadge
import com.nammapride.jatre.ui.components.JatreCard
import com.nammapride.jatre.ui.components.JatreTopBar
import com.nammapride.jatre.ui.theme.*

@Composable
fun ParkingScreen(onBack: () -> Unit) {
    var zones by remember { mutableStateOf<List<ParkingZone>>(emptyList()) }
    var contacts by remember { mutableStateOf<List<EmergencyContact>>(emptyList()) }

    LaunchedEffect(Unit) {
        JatreRepository.getParking().onSuccess {
            zones = it.zones
            contacts = it.emergencyContacts
        }
    }

    Column(Modifier.fillMaxSize().background(Cream)) {
        JatreTopBar(title = "Parking & Safety", onBack = onBack, dark = true)

        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 14.dp, vertical = 12.dp)) {
            items(zones) { zone ->
                ParkingZoneCard(zone)
                Spacer(Modifier.height(10.dp))
            }

            item {
                Spacer(Modifier.height(4.dp))
                Text("Emergency Contacts", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextDark)
                Spacer(Modifier.height(8.dp))
            }

            items(contacts) { contact ->
                JatreCard(modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)) {
                    Row(
                        Modifier.padding(14.dp).fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(contact.icon, fontSize = 22.sp)
                        Spacer(Modifier.width(12.dp))
                        Text(contact.role, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = TextDark, modifier = Modifier.weight(1f))
                        Box(
                            modifier = Modifier
                                .background(Primary.copy(alpha = 0.12f), RoundedCornerShape(20.dp))
                                .padding(horizontal = 12.dp, vertical = 4.dp),
                        ) {
                            Text(contact.number, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Primary)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ParkingZoneCard(zone: ParkingZone) {
    val free = zone.capacity - zone.used
    val fillRatio = zone.used.toFloat() / zone.capacity
    val zoneColor = when {
        fillRatio >= 0.98f -> AlertRed
        fillRatio >= 0.70f -> Primary
        else -> JatreGreen
    }

    val animatedProgress by animateFloatAsState(
        targetValue = fillRatio,
        animationSpec = tween(500),
        label = "parking_bar",
    )

    JatreCard(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(14.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
                Column {
                    Text("Parking ${zone.zone}", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = TextDark)
                    Text(zone.location, fontSize = 11.sp, color = Muted)
                }
                JatreBadge(label = "$free free", color = zoneColor)
            }
            Spacer(Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { animatedProgress },
                modifier = Modifier.fillMaxWidth().height(8.dp),
                color = zoneColor,
                trackColor = Cream,
            )
            Spacer(Modifier.height(4.dp))
            Text("${zone.used} / ${zone.capacity} vehicles", fontSize = 11.sp, color = Muted)
        }
    }
}
