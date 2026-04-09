package com.umran.dailyjournal

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.umran.dailyjournal.databinding.ActivitySplashBinding

class SplashActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySplashBinding
    private lateinit var preferenceManager: PreferenceManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        preferenceManager = PreferenceManager(this)

        if (preferenceManager.isSetupDone()) {
            Handler(Looper.getMainLooper()).postDelayed({
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }, 2000)
        } else {
            binding.layoutSetup.visibility = View.VISIBLE
            binding.btnStart.setOnClickListener {
                val name = binding.etName.text.toString().trim()
                if (name.isNotEmpty()) {
                    preferenceManager.setUserName(name)
                    preferenceManager.setSetupDone(true)
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                } else {
                    binding.etName.error = "Please enter your name"
                }
            }
        }
    }
}
