package com.mvvm.calculatorroomdhilt.domain.repository


import com.mvvm.calculatorroomdhilt.domain.model.Operation
import kotlinx.coroutines.flow.Flow

// OperationRepository.kt
interface OperationRepository {

    suspend fun getAll(): Flow<List<Operation>>
    suspend fun insert(operation: Operation)
    suspend fun clear()
}