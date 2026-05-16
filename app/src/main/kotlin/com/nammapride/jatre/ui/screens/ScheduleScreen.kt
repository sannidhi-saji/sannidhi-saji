package com.nammapride.jatre.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nammapride.jatre.data.models.Event
import com.nammapride.jatre.data.repository.JatreRepository
import com.nammapride.jatre.ui.components.JatreBadge
import com.nammapride.jatre.ui.components.JatreCard
import com.nammapride.jatre.ui.components.JatreTopBar
import com.nammapride.jatre.ui.theme.*

private val catColors = mapOf(
    "Religious" to Purple,
    "Main Event" to Primary,
    "Sports" to Blue,
    "Trade" to JatreGreen,
    "Cultural" to Maroon,
)

@Composable
fun ScheduleScreen() {
    var activeDay by remember { mutableIntStateOf(0) }
    var events by remember { mutableStateOf<List<Event>>(emptyList()) }

    LaunchedEffect(activeDay) {
        JatreRepository.getEvents(activeDay).onSuccess { events = it }
    }

    val days = listOf("Fri" to "May 2", "Sat" to "May 3", "Sun" to "May 4", "Mon" to "May 5")

    Column(Modifier.fillMaxSize().background(Cream)) {
        JatreTopBar(
            title = "Event Schedule",
            subtitle = "Kempamma Jatre 2025",
            dark = true,
            rightIcon = Icons.Filled.Search,
            onRight = {},
        )

        Row(
            Modifier.fillMaxWidth().background(CardWhite)
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            days.forEachIndexed { i, (day, date) ->
                Button(
                    onClick = { activeDay = i },
                    modifier = Modifier.weight(1f).height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (activeDay == i) Primary else Cream,
                        contentColor = if (activeDay == i) Color.White else Muted,
                    ),
                    contentPadding = PaddingValues(4.dp),
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(day, fontSize = 12.sp, fontWeight = if (activeDay == i) FontWeight.Bold else FontWeight.Medium)
                        Text(date, fontSize = 10.sp)
                    }
                }
            }
        }

        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 16.dp, vertical = 12.dp)) {
            items(events.size) { i ->
                val ev = events[i]
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Box(Modifier.width(56.dp).padding(top = 14.dp), contentAlignment = Alignment.CenterEnd) {
                        Text(ev.time, fontSize = 11.sp, color = Muted)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(Modifier.padding(top = 14.dp)) {
                            Box(
                                modifier = Modifier
                                    .size(12.dp)
                                    .background(
                                        when (ev.status) {
                                            "done" -> Muted
                                            "ongoing" -> JatreGreen
                                            else -> Border
                                        },
                                        CircleShape,
                                    ),
                            )
                        }
                        if (i < events.size - 1) {
                            Box(Modifier.width(2.dp).height(60.dp).background(Border))
                        }
                    }
                    JatreCard(
                        modifier = Modifier.weight(1f).padding(bottom = 8.dp).alpha(if (ev.status == "done") 0.6f else 1f),
                    ) {
                        Column(Modifier.padding(14.dp)) {
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Column(Modifier.weight(1f).padding(end = 8.dp)) {
                                    Text(ev.name, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = TextDark)
                                    Spacer(Modifier.height(4.dp))
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Filled.Place, null, tint = Muted, modifier = Modifier.size(11.dp))
                                        Text(" ${ev.location}", fontSize = 11.sp, color = Muted)
                                    }
                                }
                                JatreBadge(label = ev.category, color = catColors[ev.category] ?: Primary)
                            }
                            if (ev.status == "ongoing") {
                                Spacer(Modifier.height(8.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(Modifier.size(6.dp).background(JatreGreen, CircleShape))
                                    Spacer(Modifier.width(6.dp))
                                    Text("Happening now", fontSize = 11.sp, color = JatreGreen, fontWeight = FontWeight.SemiBold)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

