package com.mvvm.calculatorroomdhilt.data.repository

import com.mvvm.calculatorroomdhilt.data.local.dao.OperationDao
import com.mvvm.calculatorroomdhilt.data.mapper.toDomain
import com.mvvm.calculatorroomdhilt.data.mapper.toEntity
import com.mvvm.calculatorroomdhilt.domain.model.Operation
import com.mvvm.calculatorroomdhilt.domain.repository.OperationRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class OperationRepositoryImpl @Inject constructor(
    private val dao: OperationDao
) : OperationRepository {

    //override suspend fun clear(): Int {
    // return dao.clearOperations()
    //}
    override suspend fun clear() {
        return withContext(Dispatchers.IO) {
            dao.clearOperations()
        }
    }

    override suspend fun insert(operation: Operation) {
        dao.insertOperation(operation.toEntity())
    }

    override suspend fun getAll(): Flow<List<Operation>> {
        return dao.getAllOperations().map { list -> list.map { it.toDomain() } }
    }
}
