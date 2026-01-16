
package com.argenova.datausage

import android.content.Context
import androidx.appcompat.app.AppCompatDelegate

class ThemePrefManager(ctx: Context) {
    private val prefs = ctx.getSharedPreferences("theme", Context.MODE_PRIVATE)

    // 0 = seguir sistema, 1 = claro, 2 = oscuro
    var themeMode: Int
        get() = prefs.getInt("themeMode", 0)
        set(v) { prefs.edit().putInt("themeMode", v).apply() }

    fun apply() {
        when (themeMode) {
            1 -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            2 -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            else -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
        }
    }
}
