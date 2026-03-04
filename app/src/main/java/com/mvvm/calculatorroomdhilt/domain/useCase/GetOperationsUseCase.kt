package com.mvvm.calculatorroomdhilt.domain.useCase


import com.mvvm.calculatorroomdhilt.domain.model.Operation
import com.mvvm.calculatorroomdhilt.domain.repository.OperationRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetOperationsUseCase @Inject constructor(private val repo: OperationRepository) {
    suspend operator fun invoke(): Flow<List<Operation>> = repo.getAll()

}