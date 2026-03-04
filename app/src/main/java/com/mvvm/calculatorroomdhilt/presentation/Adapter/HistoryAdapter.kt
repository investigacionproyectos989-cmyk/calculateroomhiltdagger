package com.mvvm.calculatorroomdhilt.presentation.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.mvvm.calculatorroomdhilt.databinding.ItemHistoryBinding
import com.mvvm.calculatorroomdhilt.domain.model.Operation



// HistoryAdapter.kt
class HistoryAdapter(
    private val items: List<Operation>) : RecyclerView.Adapter<HistoryAdapter.ViewHolder>() {

    inner class ViewHolder(
        private val binding: ItemHistoryBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(op: Operation) {
            binding.tvOperation.text = op.fullOperation

        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemHistoryBinding.inflate(LayoutInflater.from(parent.context),
            parent, false)
        return ViewHolder(binding)
    }

    override fun getItemCount() = items.size

   override fun onBindViewHolder(holder: ViewHolder, position: Int) = holder.bind(items[position])
   }

