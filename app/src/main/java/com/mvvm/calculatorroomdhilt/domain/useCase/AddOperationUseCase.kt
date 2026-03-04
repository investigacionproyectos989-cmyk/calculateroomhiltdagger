package com.mvvm.calculatorroomdhilt.domain.useCase

import com.mvvm.calculatorroomdhilt.domain.model.Operation
import com.mvvm.calculatorroomdhilt.domain.repository.OperationRepository
import javax.inject.Inject

class AddOperationUseCase @Inject constructor(private val repo: OperationRepository) {
    suspend operator fun invoke(operation: Operation) = repo.insert(operation)
}