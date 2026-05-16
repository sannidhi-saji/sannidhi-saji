package com.nammapride.jatre.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nammapride.jatre.data.models.LostFoundPost
import com.nammapride.jatre.data.repository.JatreRepository
import com.nammapride.jatre.ui.components.JatreBadge
import com.nammapride.jatre.ui.components.JatreCard
import com.nammapride.jatre.ui.components.JatreTopBar
import com.nammapride.jatre.ui.theme.*

@Composable
fun LostFoundScreen(onBack: () -> Unit) {
    var tab by remember { mutableStateOf("browse") }
    var posts by remember { mutableStateOf<List<LostFoundPost>>(emptyList()) }

    LaunchedEffect(Unit) {
        JatreRepository.getLostFound().onSuccess { posts = it }
    }

    Column(Modifier.fillMaxSize().background(Cream)) {
        JatreTopBar(title = "Lost & Found", subtitle = "Help reunite people", onBack = onBack, dark = true)

        Row(
            Modifier.fillMaxWidth().background(CardWhite),
        ) {
            listOf("browse" to "Browse Posts", "report" to "Report Item").forEach { (id, label) ->
                TextButton(
                    onClick = { tab = id },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(0.dp),
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            label,
                            fontSize = 13.sp,
                            fontWeight = if (tab == id) FontWeight.Bold else FontWeight.Medium,
                            color = if (tab == id) Primary else Muted,
                        )
                        Box(
                            Modifier.fillMaxWidth().height(2.dp)
                                .background(if (tab == id) Primary else Color.Transparent),
                        )
                    }
                }
            }
        }

        if (tab == "browse") {
            LazyColumn(Modifier.fillMaxSize().padding(horizontal = 14.dp, vertical = 12.dp)) {
                items(posts) { post ->
                    JatreCard(modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp).alpha(if (post.resolved) 0.6f else 1f)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                            Text(post.emoji, fontSize = 28.sp)
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    JatreBadge(
                                        label = post.type.uppercase(),
                                        color = if (post.type == "lost") Maroon else JatreGreen,
                                    )
                                    if (post.resolved) {
                                        Spacer(Modifier.width(8.dp))
                                        JatreBadge(label = "RESOLVED", color = Muted)
                                    }
                                    Spacer(Modifier.weight(1f))
                                    Text(post.time, fontSize = 10.sp, color = Muted)
                                }
                                Spacer(Modifier.height(4.dp))
                                Text(post.item, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextDark)
                                Spacer(Modifier.height(4.dp))
                                Text(post.desc, fontSize = 12.sp, color = Muted, lineHeight = 18.sp)
                                Spacer(Modifier.height(6.dp))
                                Row(
                                    Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Text("📞 ${post.contact}", fontSize = 11.sp, color = Primary, fontWeight = FontWeight.SemiBold)
                                    if (!post.resolved) {
                                        TextButton(onClick = {}, contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)) {
                                            Text("Mark Resolved", fontSize = 11.sp, color = JatreGreen, fontWeight = FontWeight.SemiBold)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            ReportForm()
        }
    }
}

@Composable
private fun ReportForm() {
    var reportType by remember { mutableStateOf("lost") }
    var item by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }
    var contact by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("lost", "found").forEach { t ->
                Button(
                    onClick = { reportType = t },
                    modifier = Modifier.weight(1f).height(44.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (reportType == t) Primary else Cream,
                        contentColor = if (reportType == t) Color.White else Muted,
                    ),
                ) {
                    Text("I $t something", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
            }
        }
        Spacer(Modifier.height(16.dp))

        listOf(
            Triple("Item / Person Description", item, "e.g. Black leather wallet..."),
            Triple("Additional Details", desc, "Location, time, notable features..."),
            Triple("Contact Number", contact, "Your phone number"),
        ).forEach { (label, value, placeholder) ->
            Text(label, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = TextDark)
            Spacer(Modifier.height(6.dp))
            OutlinedTextField(
                value = value,
                onValueChange = {
                    when (label) {
                        "Item / Person Description" -> item = it
                        "Additional Details" -> desc = it
                        "Contact Number" -> contact = it
                    }
                },
                placeholder = { Text(placeholder, color = Muted.copy(alpha = 0.6f)) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                keyboardOptions = if (label == "Contact Number") KeyboardOptions(keyboardType = KeyboardType.Phone) else KeyboardOptions.Default,
            )
            Spacer(Modifier.height(14.dp))
        }

        Button(
            onClick = {},
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Maroon),
        ) {
            Text("Submit Report", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.White)
        }
    }
}
