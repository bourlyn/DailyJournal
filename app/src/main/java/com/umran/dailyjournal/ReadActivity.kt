package com.umran.dailyjournal

import android.os.Bundle
import android.os.Environment
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.umran.dailyjournal.databinding.ActivityReadBinding
import java.io.File
import java.io.FileOutputStream

class ReadActivity : AppCompatActivity() {
    private lateinit var binding: ActivityReadBinding
    private lateinit var journalManager: JournalManager
    private var filename: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReadBinding.inflate(layoutInflater)
        setContentView(binding.root)

        journalManager = JournalManager(this)
        filename = intent.getStringExtra("filename")

        filename?.let {
            val entry = journalManager.readEntry(it)
            binding.tvReadTitle.text = entry.title
            binding.tvReadDate.text = entry.date
            binding.tvReadContent.text = entry.content
        }

        binding.btnDelete.setOnClickListener {
            showDeleteDialog()
        }

        binding.btnExport.setOnClickListener {
            exportToExternal()
        }
    }

    private fun showDeleteDialog() {
        AlertDialog.Builder(this)
            .setTitle("Delete Entry")
            .setMessage("Are you sure you want to delete this journal entry?")
            .setPositiveButton("Delete") { _, _ ->
                filename?.let {
                    journalManager.deleteEntry(it)
                    Toast.makeText(this, "Entry deleted", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun exportToExternal() {
        filename?.let {
            val entry = journalManager.readEntry(it)
            val exportContent = "Title: ${entry.title}\nDate: ${entry.date}\n\n${entry.content}"
            
            try {
                val downloadsDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                val exportFile = File(downloadsDir, "Export_${it}")
                
                FileOutputStream(exportFile).use { fos ->
                    fos.write(exportContent.toByteArray())
                }
                
                Toast.makeText(this, "Exported to Downloads: ${exportFile.name}", Toast.LENGTH_LONG).show()
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(this, "Export failed: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
