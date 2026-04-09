package com.umran.dailyjournal

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.recyclerview.widget.LinearLayoutManager
import com.umran.dailyjournal.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var journalManager: JournalManager
    private lateinit var preferenceManager: PreferenceManager
    private lateinit var adapter: JournalAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        preferenceManager = PreferenceManager(this)
        // Apply theme before super.onCreate
        if (preferenceManager.isDarkMode()) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        }

        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        journalManager = JournalManager(this)

        setupToolbar()
        setupRecyclerView()
        setupListeners()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "Hello, ${preferenceManager.getUserName()}"
        
        binding.toolbar.setOnMenuItemClickListener {
            if (it.itemId == R.id.action_settings) {
                startActivity(Intent(this, SettingsActivity::class.java))
                true
            } else false
        }
    }

    override fun onCreateOptionsMenu(menu: android.view.Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: android.view.MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_settings -> {
                startActivity(Intent(this, SettingsActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun setupRecyclerView() {
        adapter = JournalAdapter(emptyList()) { entry ->
            val intent = Intent(this, ReadActivity::class.java).apply {
                putExtra("filename", entry.filename)
            }
            startActivity(intent)
        }
        binding.rvJournal.layoutManager = LinearLayoutManager(this)
        binding.rvJournal.adapter = adapter
    }

    private fun setupListeners() {
        binding.fabAdd.setOnClickListener {
            startActivity(Intent(this, WriteActivity::class.java))
        }

        binding.searchView.setOnQueryTextListener(object : androidx.appcompat.widget.SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filterEntries(newText ?: "")
                return true
            }
        })
    }

    private fun filterEntries(query: String) {
        val filteredFilenames = if (query.isEmpty()) {
            journalManager.getAllEntries()
        } else {
            journalManager.searchEntries(query)
        }
        
        val entries = filteredFilenames.map { journalManager.readEntry(it) }
        adapter.updateData(entries)
    }

    override fun onResume() {
        super.onResume()
        filterEntries(binding.searchView.query.toString())
        supportActionBar?.title = "Hello, ${preferenceManager.getUserName()}"
    }
}
