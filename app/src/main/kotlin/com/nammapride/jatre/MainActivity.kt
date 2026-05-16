package com.nammapride.jatre

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.nammapride.jatre.auth.SessionManager
import com.nammapride.jatre.navigation.JatreNavGraph
import com.nammapride.jatre.ui.theme.JatreTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val sessionManager = SessionManager(this)
        setContent {
            JatreTheme {
                JatreNavGraph(sessionManager)
            }
        }
    }
}
