package com.umran.dailyjournal

import android.content.Context
import android.content.SharedPreferences

class PreferenceManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)

    companion object {
        const val KEY_USER_NAME = "user_name"
        const val KEY_DARK_MODE = "dark_mode"
        const val KEY_REMINDER = "reminder_enabled"
        const val KEY_IS_SETUP_DONE = "is_setup_done"
    }

    fun setUserName(name: String) {
        prefs.edit().putString(KEY_USER_NAME, name).apply()
    }

    fun getUserName(): String? {
        return prefs.getString(KEY_USER_NAME, null)
    }

    fun setDarkMode(isEnabled: Boolean) {
        prefs.edit().putBoolean(KEY_DARK_MODE, isEnabled).apply()
    }

    fun isDarkMode(): Boolean {
        return prefs.getBoolean(KEY_DARK_MODE, false)
    }

    fun setReminder(isEnabled: Boolean) {
        prefs.edit().putBoolean(KEY_REMINDER, isEnabled).apply()
    }

    fun isReminderEnabled(): Boolean {
        return prefs.getBoolean(KEY_REMINDER, false)
    }
    
    fun setSetupDone(isDone: Boolean) {
        prefs.edit().putBoolean(KEY_IS_SETUP_DONE, isDone).apply()
    }
    
    fun isSetupDone(): Boolean {
        return prefs.getBoolean(KEY_IS_SETUP_DONE, false)
    }
}
