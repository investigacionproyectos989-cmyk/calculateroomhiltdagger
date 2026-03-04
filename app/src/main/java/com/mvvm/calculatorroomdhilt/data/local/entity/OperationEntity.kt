package com.mvvm.calculatorroomdhilt.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

//@Entity(tableName = "operations")
//data class OperationEntity (
//    @PrimaryKey(autoGenerate = true)
//    @ColumnInfo (name="id") val id:Int? = 0,
//    @ColumnInfo(name = "result") val result: String,
//    @ColumnInfo(name="fullOperation")val fullOperation: String
//
//)

@Entity(tableName = "operations")
data class OperationEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val result: String,
    val fullOperation: String
)
