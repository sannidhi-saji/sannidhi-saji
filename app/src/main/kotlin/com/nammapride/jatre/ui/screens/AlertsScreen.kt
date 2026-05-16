package com.nammapride.jatre.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import com.nammapride.jatre.data.models.Alert
import com.nammapride.jatre.data.repository.JatreRepository
import com.nammapride.jatre.ui.components.JatreBadge
import com.nammapride.jatre.ui.components.JatreTopBar
import com.nammapride.jatre.ui.theme.*

@Composable
fun AlertsScreen() {
    var alerts by remember { mutableStateOf<List<Alert>>(emptyList()) }
    var filter by remember { mutableStateOf("all") }

    LaunchedEffect(Unit) {
        JatreRepository.getAlerts().onSuccess { alerts = it }
    }

    val filters = listOf("all", "emergency", "schedule", "announcement")
    val typeColors = mapOf("emergency" to AlertRed, "schedule" to Blue, "announcement" to JatreGreen)
    val filtered = if (filter == "all") alerts else alerts.filter { it.type == filter }

    Column(Modifier.fillMaxSize().background(Cream)) {
        JatreTopBar(title = "Announcements", subtitle = "Real-time updates", dark = true)

        Row(
            Modifier.fillMaxWidth().background(CardWhite)
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            filters.forEach { f ->
                Button(
                    onClick = { filter = f },
                    shape = RoundedCornerShape(20.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 5.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (filter == f) Primary else Cream,
                        contentColor = if (filter == f) Color.White else Muted,
                    ),
                    modifier = Modifier.height(32.dp),
                ) {
                    Text(f.replaceFirstChar { it.uppercase() }, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }

        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 14.dp, vertical = 12.dp)) {
            items(filtered) { alert ->
                val borderColor = typeColors[alert.type] ?: Primary
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 10.dp)
                        .background(CardWhite, RoundedCornerShape(16.dp))
                        .border(
                            width = 1.dp,
                            color = Border,
                            shape = RoundedCornerShape(16.dp),
                        ),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 3.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .width(3.dp)
                                .fillMaxHeight()
                                .background(borderColor, RoundedCornerShape(topStart = 16.dp, bottomStart = 16.dp)),
                        )
                        Row(Modifier.padding(12.dp)) {
                            Text(alert.icon, fontSize = 24.sp)
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) {
                                Row(
                                    Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.Top,
                                ) {
                                    Text(
                                        alert.title,
                                        fontSize = 13.sp, fontWeight = FontWeight.Bold,
                                        color = TextDark, modifier = Modifier.weight(1f).padding(end = 8.dp),
                                    )
                                    Text(alert.time, fontSize = 10.sp, color = Muted)
                                }
                                Spacer(Modifier.height(4.dp))
                                Text(alert.body, fontSize = 12.sp, color = Muted, lineHeight = 18.sp)
                                Spacer(Modifier.height(6.dp))
                                JatreBadge(label = alert.type, color = borderColor)
                            }
                        }
                    }
                }
            }
        }
    }
}
