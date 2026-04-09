package com.umran.dailyjournal

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.umran.dailyjournal.databinding.ActivitySettingsBinding

class SettingsActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySettingsBinding
    private lateinit var preferenceManager: PreferenceManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        preferenceManager = PreferenceManager(this)

        // Load current settings
        binding.etSettingsName.setText(preferenceManager.getUserName())
        binding.switchDarkMode.isChecked = preferenceManager.isDarkMode()
        binding.switchReminder.isChecked = preferenceManager.isReminderEnabled()

        binding.btnSaveSettings.setOnClickListener {
            val newName = binding.etSettingsName.text.toString().trim()
            if (newName.isNotEmpty()) {
                preferenceManager.setUserName(newName)
                preferenceManager.setDarkMode(binding.switchDarkMode.isChecked)
                preferenceManager.setReminder(binding.switchReminder.isChecked)

                // Apply Dark Mode immediately
                if (binding.switchDarkMode.isChecked) {
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
                } else {
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                }

                Toast.makeText(this, "Settings saved!", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                binding.etSettingsName.error = "Name cannot be empty"
            }
        }
    }
}
