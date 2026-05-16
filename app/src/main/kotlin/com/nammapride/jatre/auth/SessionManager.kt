package com.nammapride.jatre.auth

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("jatre_session", Context.MODE_PRIVATE)

    fun saveSession(token: String, name: String) {
        prefs.edit().putString("token", token).putString("name", name).apply()
    }

    fun getToken(): String? = prefs.getString("token", null)
    fun getName(): String = prefs.getString("name", "") ?: ""
    fun isLoggedIn(): Boolean = getToken() != null

    fun clearSession() {
        prefs.edit().clear().apply()
    }
}
