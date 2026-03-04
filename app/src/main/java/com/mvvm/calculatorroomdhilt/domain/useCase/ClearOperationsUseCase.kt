package com.mvvm.calculatorroomdhilt.domain.useCase

import com.mvvm.calculatorroomdhilt.domain.repository.OperationRepository
import javax.inject.Inject

class ClearOperationsUseCase @Inject constructor(private val repo: OperationRepository) {
    suspend operator fun invoke() = repo.clear()
}
