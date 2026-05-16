package com.nammapride.jatre.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nammapride.jatre.ui.theme.*

data class NavItem(val route: String, val icon: ImageVector, val label: String)

val navItems = listOf(
    NavItem("home", Icons.Filled.Home, "Home"),
    NavItem("schedule", Icons.Filled.CalendarMonth, "Schedule"),
    NavItem("map", Icons.Filled.Map, "Map"),
    NavItem("alerts", Icons.Filled.Notifications, "Alerts"),
    NavItem("feedback", Icons.Filled.Star, "Feedback"),
)

@Composable
fun JatreBottomNav(currentRoute: String, onNav: (String) -> Unit) {
    NavigationBar(
        containerColor = CardWhite,
        tonalElevation = 0.dp,
        modifier = Modifier.height(64.dp),
    ) {
        navItems.forEach { item ->
            val selected = currentRoute == item.route
            NavigationBarItem(
                selected = selected,
                onClick = { onNav(item.route) },
                icon = {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(32.dp)
                            .background(
                                if (selected) Primary.copy(alpha = 0.12f) else Color.Transparent,
                                RoundedCornerShape(20.dp),
                            ),
                    ) {
                        Icon(
                            item.icon,
                            contentDescription = item.label,
                            tint = if (selected) Primary else Muted,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                },
                label = {
                    Text(
                        item.label,
                        fontSize = 10.sp,
                        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                        color = if (selected) Primary else Muted,
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = Color.Transparent,
                    selectedIconColor = Primary,
                    unselectedIconColor = Muted,
                ),
            )
        }
    }
}
