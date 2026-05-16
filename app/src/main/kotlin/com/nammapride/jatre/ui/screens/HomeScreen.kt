package com.nammapride.jatre.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nammapride.jatre.data.models.Event
import com.nammapride.jatre.data.repository.JatreRepository
import com.nammapride.jatre.ui.components.JatreBadge
import com.nammapride.jatre.ui.components.JatreCard
import com.nammapride.jatre.ui.theme.*

@Composable
fun HomeScreen(
    onNav: (String) -> Unit,
    onSubScreen: (String) -> Unit,
) {
    var events by remember { mutableStateOf<List<Event>>(emptyList()) }
    LaunchedEffect(Unit) {
        JatreRepository.getEvents(0).onSuccess { events = it.take(3) }
    }

    val quickLinks = listOf(
        Triple("lostfound", Icons.Filled.FindInPage, "Lost &\nFound") to (Maroon to Maroon.copy(alpha = 0.1f)),
        Triple("cultural", Icons.Filled.MenuBook, "Cultural\nStories") to (JatreGreen to JatreGreen.copy(alpha = 0.1f)),
        Triple("parking", Icons.Filled.LocalParking, "Parking &\nSafety") to (Blue to Blue.copy(alpha = 0.1f)),
        Triple("feedback", Icons.Filled.Star, "Rate Event") to (Purple to Purple.copy(alpha = 0.1f)),
    )

    LazyColumn(modifier = Modifier.fillMaxSize().background(Cream)) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.linearGradient(listOf(Maroon, Primary, Accent)))
                    .padding(16.dp),
            ) {
                Column {
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top,
                    ) {
                        Column {
                            Text("ಸ್ವಾಗತ · Welcome", fontSize = 13.sp, color = Color.White.copy(alpha = 0.75f))
                            Text(
                                "Kempamma Jatre 2025",
                                fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = Color.White,
                                lineHeight = 26.sp,
                            )
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(Modifier.size(6.dp).background(StatusDot, androidx.compose.foundation.shape.CircleShape))
                                Spacer(Modifier.width(6.dp))
                                Text("Live Now · Dharwad, Karnataka", fontSize = 12.sp, color = Color.White.copy(alpha = 0.75f))
                            }
                        }
                        Text("🏮", fontSize = 40.sp)
                    }
                    Spacer(Modifier.height(16.dp))
                    Row(
                        Modifier.fillMaxWidth()
                            .background(Color.White.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
                            .padding(horizontal = 14.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text("May 2–5, 2025", fontSize = 12.sp, color = Color.White)
                        Text("Day 1 of 4", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
                    }
                }
            }
        }

        item {
            Column(
                Modifier.fillMaxWidth()
                    .background(Cream)
                    .padding(start = 14.dp, end = 14.dp, top = 14.dp),
            ) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    quickLinks.chunked(1).take(2).flatten().let { row ->
                        row.forEach { (triple, colors) ->
                            val (id, icon, label) = triple
                            val (color, bg) = colors
                            QuickActionCard(
                                id = id, icon = icon, label = label,
                                color = color, bg = bg,
                                onClick = { onSubScreen(id) },
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }
                }
                Spacer(Modifier.height(10.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    quickLinks.drop(2).forEach { (triple, colors) ->
                        val (id, icon, label) = triple
                        val (color, bg) = colors
                        QuickActionCard(
                            id = id, icon = icon, label = label,
                            color = color, bg = bg,
                            onClick = { if (id == "feedback") onNav("feedback") else onSubScreen(id) },
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
                Spacer(Modifier.height(16.dp))

                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text("Live Events", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = TextDark)
                    TextButton(onClick = { onNav("schedule") }) {
                        Text("See all", fontSize = 12.sp, color = Primary, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }

        items(events) { ev ->
            JatreCard(modifier = Modifier.padding(horizontal = 14.dp).padding(bottom = 8.dp)) {
                Row(
                    Modifier.padding(14.dp).fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top,
                ) {
                    Column(Modifier.weight(1f).padding(end = 8.dp)) {
                        Text(ev.name, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = TextDark)
                        Spacer(Modifier.height(4.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Place, null, tint = Muted, modifier = Modifier.size(12.dp))
                            Text(" ${ev.location} · ${ev.time}", fontSize = 12.sp, color = Muted)
                        }
                    }
                    JatreBadge(
                        label = if (ev.status == "ongoing") "● LIVE" else "UPCOMING",
                        color = if (ev.status == "ongoing") JatreGreen else Blue,
                    )
                }
            }
        }

        item {
            Box(
                modifier = Modifier
                    .padding(horizontal = 14.dp, vertical = 8.dp)
                    .fillMaxWidth()
                    .background(
                        Brush.linearGradient(listOf(Accent.copy(alpha = 0.13f), Primary.copy(alpha = 0.10f))),
                        RoundedCornerShape(14.dp),
                    )
                    .clickable { onNav("alerts") }
                    .padding(12.dp),
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Warning, null, tint = Primary, modifier = Modifier.size(20.dp))
                    Spacer(Modifier.width(10.dp))
                    Column(Modifier.weight(1f)) {
                        Text("New Announcement", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Primary)
                        Text("Rathotsava route changed — tap to view", fontSize = 11.sp, color = Muted)
                    }
                    Icon(Icons.Filled.ChevronRight, null, tint = Primary, modifier = Modifier.size(16.dp))
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun QuickActionCard(
    id: String,
    icon: ImageVector,
    label: String,
    color: Color,
    bg: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    JatreCard(onClick = onClick, modifier = modifier) {
        Row(
            Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                Modifier.size(40.dp).background(bg, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(icon, null, tint = color, modifier = Modifier.size(20.dp))
            }
            Spacer(Modifier.width(10.dp))
            Text(
                label,
                fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                color = TextDark, lineHeight = 16.sp,
            )
        }
    }
}
