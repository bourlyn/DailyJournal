package com.umran.dailyjournal

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.umran.dailyjournal.databinding.ItemJournalBinding

class JournalAdapter(
    private var entries: List<JournalManager.JournalEntry>,
    private val onItemClick: (JournalManager.JournalEntry) -> Unit
) : RecyclerView.Adapter<JournalAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemJournalBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemJournalBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val entry = entries[position]
        holder.binding.tvTitle.text = entry.title
        holder.binding.tvDate.text = entry.date
        holder.itemView.setOnClickListener { onItemClick(entry) }
    }

    override fun getItemCount(): Int = entries.size

    fun updateData(newEntries: List<JournalManager.JournalEntry>) {
        entries = newEntries
        notifyDataSetChanged()
    }
}
