package com.example.myapplication
import android.content.Context
import android.content.SharedPreferences

class PrefManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("AppPrefs", Context.MODE_PRIVATE)

    fun setLoggedIn(isLoggedIn: Boolean) {
        prefs.edit().putBoolean("IS_LOGGED_IN", isLoggedIn).apply()
    }

    fun isLoggedIn(): Boolean = prefs.getBoolean("IS_LOGGED_IN", false)

    fun saveTheme(isDark: Boolean) {
        prefs.edit().putBoolean("IS_DARK_THEME", isDark).apply()
    }

    fun isDarkTheme(): Boolean = prefs.getBoolean("IS_DARK_THEME", false)
}