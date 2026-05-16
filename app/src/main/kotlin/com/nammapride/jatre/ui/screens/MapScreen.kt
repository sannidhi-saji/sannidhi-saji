package com.nammapride.jatre.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nammapride.jatre.ui.components.JatreCard
import com.nammapride.jatre.ui.components.JatreTopBar
import com.nammapride.jatre.ui.theme.*

private data class Marker(val id: Int, val label: String, val emoji: String, val xPct: Float, val yPct: Float, val color: Color)

private val markers = listOf(
    Marker(1, "Main Stage", "🎭", 0.48f, 0.30f, Primary),
    Marker(2, "Temple", "🛕", 0.28f, 0.22f, Maroon),
    Marker(3, "Food Court", "🍽️", 0.68f, 0.45f, Accent),
    Marker(4, "First Aid", "🏥", 0.20f, 0.62f, AlertRed),
    Marker(5, "Parking A", "🅿️", 0.80f, 0.20f, Blue),
    Marker(6, "Parking B", "🅿️", 0.15f, 0.80f, Blue),
    Marker(7, "Arena", "🤼", 0.55f, 0.68f, JatreGreen),
    Marker(8, "Exit", "🚪", 0.88f, 0.72f, Muted),
    Marker(9, "Entry", "🎪", 0.10f, 0.40f, JatreGreen),
)

@Composable
fun MapScreen() {
    var selectedId by remember { mutableStateOf<Int?>(null) }

    val legendItems = listOf("🛕" to "Religious", "🎭" to "Stage", "🏥" to "First Aid", "🅿️" to "Parking")
    val keyLocations = listOf(
        Triple("🏥", "First Aid Center", "West Gate, near Entry"),
        Triple("🅿️", "Parking Zone A", "North end · 200 vehicles"),
        Triple("🚒", "Fire Safety Post", "East Arena entrance"),
    )

    Column(Modifier.fillMaxSize().background(Cream)) {
        JatreTopBar(title = "Fair Map", subtitle = "Tap markers for info", dark = true)

        LazyColumn(Modifier.fillMaxSize()) {
            item {
                Box(
                    modifier = Modifier
                        .padding(horizontal = 14.dp)
                        .fillMaxWidth()
                        .height(320.dp)
                        .background(Color(0xFFE8F5E9), RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp))
                        .clip(RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp)),
                ) {
                    for (i in 0..4) {
                        Box(Modifier.fillMaxWidth().height(1.dp).offset(y = (i * 64).dp).background(Color.Black.copy(alpha = 0.06f)))
                        Box(Modifier.fillMaxHeight().width(1.dp).offset(x = (i * 80).dp).background(Color.Black.copy(alpha = 0.06f)))
                    }
                    Box(Modifier.padding(vertical = 121.dp).fillMaxWidth().height(14.dp).background(Color(0xFFC8D8A0), RoundedCornerShape(4.dp)))
                    Box(Modifier.padding(horizontal = 153.dp).fillMaxHeight().width(14.dp).background(Color(0xFFC8D8A0), RoundedCornerShape(4.dp)))

                    markers.forEach { m ->
                        val isSelected = m.id == selectedId
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .wrapContentSize(Alignment.TopStart)
                                .offset(
                                    x = (m.xPct * 380 - 16).dp,
                                    y = (m.yPct * 310 - 16).dp,
                                )
                                .scale(if (isSelected) 1.2f else 1f)
                                .clickable { selectedId = if (isSelected) null else m.id },
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .rotate(-45f)
                                        .background(m.color, RoundedCornerShape(topStart = 50f, topEnd = 50f, bottomStart = 0f, bottomEnd = 50f))
                                        .shadow(if (isSelected) 4.dp else 0.dp, RoundedCornerShape(50)),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Text(m.emoji, fontSize = 14.sp, modifier = Modifier.rotate(45f))
                                }
                                if (isSelected) {
                                    Spacer(Modifier.height(2.dp))
                                    Box(
                                        modifier = Modifier
                                            .background(Color.White, RoundedCornerShape(8.dp))
                                            .padding(horizontal = 8.dp, vertical = 3.dp),
                                    ) {
                                        Text(m.label, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = TextDark)
                                    }
                                }
                            }
                        }
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .wrapContentSize(Alignment.TopStart)
                            .offset(x = (0.38f * 380 - 7).dp, y = (0.55f * 310 - 7).dp)
                            .size(14.dp)
                            .background(Blue, CircleShape),
                    )
                }
            }

            item {
                Column(Modifier.padding(12.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        legendItems.forEach { (emoji, label) ->
                            Row(
                                Modifier.background(CardWhite, RoundedCornerShape(20.dp))
                                    .padding(horizontal = 10.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(emoji, fontSize = 12.sp)
                                Spacer(Modifier.width(4.dp))
                                Text(label, fontSize = 11.sp, color = Muted)
                            }
                        }
                    }

                    Spacer(Modifier.height(12.dp))
                    Text("Key Locations", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextDark)
                    Spacer(Modifier.height(8.dp))

                    keyLocations.forEach { (emoji, name, detail) ->
                        JatreCard(modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)) {
                            Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                Text(emoji, fontSize = 24.sp)
                                Spacer(Modifier.width(12.dp))
                                Column {
                                    Text(name, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = TextDark)
                                    Text(detail, fontSize = 11.sp, color = Muted)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
