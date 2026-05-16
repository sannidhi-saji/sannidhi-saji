package com.nammapride.jatre.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nammapride.jatre.ui.components.JatreCard
import com.nammapride.jatre.ui.components.JatreTopBar
import com.nammapride.jatre.ui.theme.*

@Composable
fun FeedbackScreen(onBack: (() -> Unit)? = null) {
    var overall by remember { mutableIntStateOf(0) }
    var ratings by remember { mutableStateOf(mapOf("cleanliness" to 0, "safety" to 0, "crowd" to 0, "facilities" to 0)) }
    var suggestions by remember { mutableStateOf("") }
    var submitted by remember { mutableStateOf(false) }

    val cats = listOf(
        Triple("cleanliness", "Cleanliness", "🧹"),
        Triple("safety", "Safety", "🛡️"),
        Triple("crowd", "Crowd Management", "👥"),
        Triple("facilities", "Facilities", "🏗️"),
    )

    if (submitted) {
        Column(
            Modifier.fillMaxSize().background(Cream),
        ) {
            JatreTopBar(title = "Feedback", onBack = { submitted = false }, dark = true)
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(40.dp)) {
                    Text("🙏", fontSize = 64.sp)
                    Spacer(Modifier.height(16.dp))
                    Text("ಧನ್ಯವಾದ!", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = TextDark)
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "Thank you for your feedback. Your input helps make future Jatre events better for everyone.",
                        fontSize = 14.sp, color = Muted, lineHeight = 22.sp, textAlign = TextAlign.Center,
                    )
                    Spacer(Modifier.height(28.dp))
                    Button(
                        onClick = { submitted = false; overall = 0; ratings = ratings.mapValues { 0 }; suggestions = "" },
                        shape = RoundedCornerShape(100.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Primary),
                    ) {
                        Text("Submit Another", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }
                }
            }
        }
        return
    }

    Column(Modifier.fillMaxSize().background(Cream)) {
        JatreTopBar(title = "Feedback", subtitle = "Rate your experience", onBack = onBack, dark = true)

        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp),
        ) {
            JatreCard(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)) {
                Column(Modifier.padding(14.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Overall Experience", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextDark)
                    Spacer(Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        for (n in 1..5) {
                            TextButton(
                                onClick = { overall = n },
                                contentPadding = PaddingValues(4.dp),
                                modifier = Modifier.size(48.dp).alpha(if (n <= overall) 1f else 0.3f),
                            ) {
                                Text("⭐", fontSize = 32.sp)
                            }
                        }
                    }
                    if (overall > 0) {
                        Spacer(Modifier.height(8.dp))
                        Text(
                            listOf("", "Poor", "Fair", "Good", "Great", "Excellent!")[overall],
                            fontSize = 12.sp, color = Muted,
                        )
                    }
                }
            }

            cats.forEach { (id, label, emoji) ->
                JatreCard(modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp)) {
                    Row(
                        Modifier.padding(14.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(emoji, fontSize = 18.sp)
                            Spacer(Modifier.width(8.dp))
                            Text(label, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = TextDark)
                        }
                        Row {
                            for (n in 1..5) {
                                TextButton(
                                    onClick = { ratings = ratings + (id to n) },
                                    contentPadding = PaddingValues(2.dp),
                                    modifier = Modifier.size(32.dp).alpha(if (n <= (ratings[id] ?: 0)) 1f else 0.3f),
                                ) {
                                    Text("⭐", fontSize = 18.sp)
                                }
                            }
                        }
                    }
                }
            }

            JatreCard(modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)) {
                Column(Modifier.padding(14.dp)) {
                    Text("Suggestions / Issues", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = TextDark)
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = suggestions,
                        onValueChange = { suggestions = it },
                        placeholder = { Text("Tap to add your feedback...", color = Muted.copy(alpha = 0.6f)) },
                        modifier = Modifier.fillMaxWidth().height(100.dp),
                        shape = RoundedCornerShape(10.dp),
                    )
                }
            }

            Button(
                onClick = { submitted = true },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(100.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Primary),
            ) {
                Text("Submit Feedback", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            }
        }
    }
}
