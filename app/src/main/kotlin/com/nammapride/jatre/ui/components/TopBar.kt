package com.nammapride.jatre.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nammapride.jatre.ui.theme.*

@Composable
fun JatreTopBar(
    title: String,
    subtitle: String? = null,
    onBack: (() -> Unit)? = null,
    rightIcon: ImageVector? = null,
    onRight: (() -> Unit)? = null,
    dark: Boolean = false,
) {
    val gradient = Brush.linearGradient(listOf(Maroon, Primary, Accent))
    val bg = if (dark) gradient else Brush.linearGradient(listOf(CardWhite, CardWhite))
    val fg = if (dark) Color.White else TextDark
    val subFg = if (dark) Color.White.copy(alpha = 0.8f) else Muted

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(bg)
            .padding(horizontal = 8.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (onBack != null) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = fg)
            }
        } else {
            Spacer(Modifier.width(8.dp))
        }

        Column(Modifier.weight(1f)) {
            Text(title, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = fg)
            if (subtitle != null) {
                Text(subtitle, fontSize = 12.sp, color = subFg)
            }
        }

        if (rightIcon != null && onRight != null) {
            IconButton(onClick = onRight) {
                Icon(rightIcon, contentDescription = null, tint = fg)
            }
        }
    }
}
