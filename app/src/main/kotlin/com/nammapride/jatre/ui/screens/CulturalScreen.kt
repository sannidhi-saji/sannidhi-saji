package com.nammapride.jatre.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nammapride.jatre.data.models.CulturalStory
import com.nammapride.jatre.data.repository.JatreRepository
import com.nammapride.jatre.ui.components.JatreBadge
import com.nammapride.jatre.ui.components.JatreCard
import com.nammapride.jatre.ui.components.JatreTopBar
import com.nammapride.jatre.ui.theme.*

@Composable
fun CulturalScreen(onBack: () -> Unit) {
    var stories by remember { mutableStateOf<List<CulturalStory>>(emptyList()) }
    var selected by remember { mutableStateOf<CulturalStory?>(null) }

    LaunchedEffect(Unit) {
        JatreRepository.getCultural().onSuccess { stories = it }
    }

    if (selected != null) {
        CulturalDetailScreen(story = selected!!, onBack = { selected = null })
    } else {
        Column(Modifier.fillMaxSize().background(Cream)) {
            JatreTopBar(title = "Cultural Stories", subtitle = "Heritage of Jatre", onBack = onBack, dark = true)

            LazyColumn(Modifier.fillMaxSize().padding(horizontal = 14.dp, vertical = 12.dp)) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(JatreGreen.copy(alpha = 0.1f), RoundedCornerShape(16.dp))
                            .padding(14.dp)
                            .padding(bottom = 4.dp),
                    ) {
                        Column {
                            Text(
                                "ಜಾತ್ರೆ ವಿಶ್ವ — World of Jatre",
                                fontSize = 13.sp, fontWeight = FontWeight.Bold, color = JatreGreen,
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                "Explore the rich traditions, legends and living heritage of village fairs in Karnataka.",
                                fontSize = 12.sp, color = Muted, lineHeight = 18.sp,
                            )
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                }

                items(stories) { story ->
                    JatreCard(
                        onClick = { selected = story },
                        modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp),
                    ) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(52.dp)
                                    .background(Primary.copy(alpha = 0.12f), RoundedCornerShape(14.dp)),
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(story.emoji, fontSize = 26.sp)
                            }
                            Spacer(Modifier.width(14.dp))
                            Column(Modifier.weight(1f)) {
                                Text(story.title, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextDark)
                                Spacer(Modifier.height(3.dp))
                                Text(story.summary, fontSize = 11.sp, color = Muted, lineHeight = 16.sp, maxLines = 2)
                                Spacer(Modifier.height(5.dp))
                                JatreBadge(label = story.category, color = Maroon)
                            }
                            Icon(Icons.Filled.ChevronRight, null, tint = Muted, modifier = Modifier.size(16.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CulturalDetailScreen(story: CulturalStory, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().background(Cream)) {
        JatreTopBar(title = story.category, onBack = onBack, dark = true)

        Column(
            Modifier.fillMaxWidth().padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(story.emoji, fontSize = 48.sp)
            Spacer(Modifier.height(16.dp))
            Text(
                story.title,
                fontSize = 20.sp, fontWeight = FontWeight.ExtraBold,
                color = TextDark, textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(12.dp))
            Box(Modifier.width(40.dp).height(3.dp).background(Primary, RoundedCornerShape(2.dp)))
            Spacer(Modifier.height(20.dp))
            Text(story.body, fontSize = 14.sp, color = Muted, lineHeight = 24.sp, textAlign = TextAlign.Start)
        }
    }
}
