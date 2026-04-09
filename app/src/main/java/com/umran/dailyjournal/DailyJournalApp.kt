package com.umran.dailyjournal

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate

class DailyJournalApp : Application() {
    override fun onCreate() {
        super.onCreate()
        val preferenceManager = PreferenceManager(this)
        if (preferenceManager.isDarkMode()) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        }
    }
}
