package com.example.smarttaskmanager.data.preferences

import android.content.Context

class UserPreferences(context: Context) {

    private val sharedPreferences = context.getSharedPreferences(
        PREF_NAME,
        Context.MODE_PRIVATE
    )

    var userName: String
        get() = sharedPreferences.getString(KEY_USER_NAME, "Alex") ?: "Alex"
        set(value) {
            sharedPreferences.edit().putString(KEY_USER_NAME, value.trim().ifBlank { "Alex" }).apply()
        }

    var darkTheme: Boolean
        get() = sharedPreferences.getBoolean(KEY_DARK_THEME, false)
        set(value) {
            sharedPreferences.edit().putBoolean(KEY_DARK_THEME, value).apply()
        }

    companion object {
        private const val PREF_NAME = "smart_task_manager_prefs"
        private const val KEY_USER_NAME = "user_name"
        private const val KEY_DARK_THEME = "dark_theme"
    }
}