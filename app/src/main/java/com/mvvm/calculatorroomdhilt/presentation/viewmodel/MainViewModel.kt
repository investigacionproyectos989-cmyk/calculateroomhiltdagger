package com.mvvm.calculatorroomdhilt.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mvvm.calculatorroomdhilt.domain.model.Operation
import com.mvvm.calculatorroomdhilt.domain.useCase.AddOperationUseCase
import com.mvvm.calculatorroomdhilt.domain.useCase.ClearOperationsUseCase
import com.mvvm.calculatorroomdhilt.domain.useCase.GetOperationsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val addOperationUseCase: AddOperationUseCase,
    private val getOperationsUseCase: GetOperationsUseCase,
    private val clearOperationsUseCase: ClearOperationsUseCase
) : ViewModel() {

    private val _history = MutableStateFlow<List<Operation>>(emptyList())
    val history: StateFlow<List<Operation>> = _history.asStateFlow()

    init {
        loadHistory()
    }

    private fun loadHistory() {
        viewModelScope.launch {
            getOperationsUseCase()
                .distinctUntilChanged()
                .collect { operations ->
                    _history.value = operations
                }
        }
    }

    fun saveOperation(result: String, full: String) {
        viewModelScope.launch {
            val operation = Operation(result = result, fullOperation = full)
            addOperationUseCase(operation)
        }
    }


    fun clearHistory() {
    viewModelScope.launch { clearOperationsUseCase() }

    }}
