package com.example.data.local

import android.content.Context
import androidx.core.content.edit

enum class AppColorTheme(
    val id: String,
    val labelBn: String,
    val labelEn: String,
    val emoji: String,
    val swatchHex: Long
) {
    CORAL("coral", "হুডি লাল", "Coral Red", "❤️", 0xFFFF4D57),
    OCEAN("ocean", "আকাশ নীল", "Ocean Blue", "💙", 0xFF0284C7),
    EMERALD("emerald", "সবুজ বাগান", "Emerald Mint", "💚", 0xFF059669),
    BERRY("berry", "বেগুনি জাদু", "Berry Magic", "💜", 0xFF7C3AED),
    MANGO("mango", "সোনালি আম", "Sunny Mango", "🧡", 0xFFEA580C);

    companion object {
        fun fromId(id: String?): AppColorTheme =
            entries.firstOrNull { it.id == id } ?: CORAL
    }
}

class ThemePreferences(context: Context) {
    private val prefs = context.applicationContext.getSharedPreferences(
        "junaid_mubin_prefs",
        Context.MODE_PRIVATE
    )

    fun isDarkMode(): Boolean = prefs.getBoolean(KEY_DARK_MODE, false)

    fun setDarkMode(enabled: Boolean) {
        prefs.edit { putBoolean(KEY_DARK_MODE, enabled) }
    }

    fun getColorTheme(): AppColorTheme =
        AppColorTheme.fromId(prefs.getString(KEY_COLOR_THEME, AppColorTheme.CORAL.id))

    fun setColorTheme(theme: AppColorTheme) {
        prefs.edit { putString(KEY_COLOR_THEME, theme.id) }
    }

    companion object {
        private const val KEY_DARK_MODE = "dark_mode_enabled"
        private const val KEY_COLOR_THEME = "selected_color_theme"
    }
}
