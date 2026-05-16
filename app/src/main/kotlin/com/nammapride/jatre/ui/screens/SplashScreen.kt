package com.nammapride.jatre.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nammapride.jatre.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onDone: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(2500)
        onDone()
    }

    val infiniteTransition = rememberInfiniteTransition(label = "dots")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.linearGradient(listOf(Maroon, Primary, Accent))),
        contentAlignment = Alignment.Center,
    ) {
        for (i in 0..4) {
            Box(
                modifier = Modifier
                    .size((80 + i * 60).dp)
                    .background(Color.Transparent, CircleShape),
            )
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("🏮", fontSize = 64.sp)
            Spacer(Modifier.height(16.dp))
            Text(
                "Jatre",
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White,
                letterSpacing = (-0.5).sp,
            )
            Text(
                "ನಮ್ಮ ಹೆಮ್ಮೆ",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White.copy(alpha = 0.9f),
            )
            Text(
                "Namma Pride",
                fontSize = 13.sp,
                color = Color.White.copy(alpha = 0.7f),
            )
            Spacer(Modifier.height(16.dp))
            Text(
                "Your digital companion for village fairs",
                fontSize = 12.sp,
                color = Color.White.copy(alpha = 0.6f),
            )
            Spacer(Modifier.height(48.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(0, 33, 66).forEachIndexed { i, offsetPercent ->
                    val scale by infiniteTransition.animateFloat(
                        initialValue = 1f,
                        targetValue = 1.5f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(600, delayMillis = i * 200),
                            repeatMode = RepeatMode.Reverse,
                        ),
                        label = "dot$i",
                    )
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .scale(scale)
                            .background(
                                Color.White.copy(alpha = 0.4f + i * 0.2f),
                                CircleShape,
                            ),
                    )
                }
            }
        }
    }
}
