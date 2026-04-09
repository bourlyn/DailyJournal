package com.umran.dailyjournal

import android.content.Context
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

class JournalManager(private val context: Context) {
    private val encryptionKey = "my_secret_key"

    fun saveEntry(title: String, content: String) {
        val timestamp = SimpleDateFormat("yyyy-MM-dd_HH-mm-ss", Locale.getDefault()).format(Date())
        val filename = "journal_${timestamp}.txt"
        val fullContent = "$title\n${SimpleDateFormat("dd MMMM yyyy HH:mm", Locale.getDefault()).format(Date())}\n\n$content"
        
        val encryptedContent = xorCipher(fullContent)
        
        context.openFileOutput(filename, Context.MODE_PRIVATE).use {
            it.write(encryptedContent.toByteArray())
        }
    }

    fun getAllEntries(): List<String> {
        return context.fileList()
            .filter { it.startsWith("journal_") }
            .sortedDescending() // terbaru di atas
    }

    fun readEntry(filename: String): JournalEntry {
        val encryptedContent = context.openFileInput(filename).bufferedReader().readText()
        val decryptedContent = xorCipher(encryptedContent)
        val lines = decryptedContent.lines()
        
        val title = lines.getOrNull(0) ?: "No Title"
        val date = lines.getOrNull(1) ?: "No Date"
        val content = if (lines.size > 3) lines.drop(3).joinToString("\n") else ""
        
        return JournalEntry(title, date, content, filename)
    }

    fun deleteEntry(filename: String) {
        context.deleteFile(filename)
    }

    fun searchEntries(query: String): List<String> {
        return getAllEntries().filter { filename ->
            val entry = readEntry(filename)
            entry.title.contains(query, ignoreCase = true) || entry.content.contains(query, ignoreCase = true)
        }
    }

    private fun xorCipher(input: String): String {
        val output = StringBuilder()
        for (i in input.indices) {
            output.append((input[i].code xor encryptionKey[i % encryptionKey.length].code).toChar())
        }
        return output.toString()
    }

    data class JournalEntry(val title: String, val date: String, val content: String, val filename: String)
}
