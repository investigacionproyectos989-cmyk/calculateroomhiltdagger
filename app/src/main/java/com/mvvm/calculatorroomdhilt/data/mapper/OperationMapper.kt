package com.mvvm.calculatorroomdhilt.data.mapper

import com.mvvm.calculatorroomdhilt.data.local.entity.OperationEntity
import com.mvvm.calculatorroomdhilt.domain.model.Operation

fun OperationEntity.toDomain(): Operation {
    return Operation(id, result, fullOperation)
}

fun Operation.toEntity(): OperationEntity {
    return OperationEntity(id ?: 0, result, fullOperation)
}

