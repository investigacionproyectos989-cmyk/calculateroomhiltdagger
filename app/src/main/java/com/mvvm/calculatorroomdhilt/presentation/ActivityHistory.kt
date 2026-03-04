package com.mvvm.calculatorroomdhilt.presentation

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.mvvm.calculatorroomdhilt.databinding.ActivityHistoryBinding
import com.mvvm.calculatorroomdhilt.presentation.Adapter.HistoryAdapter
import com.mvvm.calculatorroomdhilt.presentation.viewmodel.MainViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HistoryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHistoryBinding
    private val viewModel: MainViewModel by viewModels()
    private var adapter: HistoryAdapter? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        observeHistory()

        binding.btnClearHistory.setOnClickListener{
            viewModel.clearHistory()
        }


    }
    private fun setupRecyclerView() {
        binding.recyclerViewHistory.layoutManager = LinearLayoutManager(this)
    }

    private fun observeHistory() {
        lifecycleScope.launchWhenStarted {
            viewModel.history.collect { list ->
                adapter = HistoryAdapter(list)
                binding.recyclerViewHistory.adapter = adapter
            }
        }
    }
}