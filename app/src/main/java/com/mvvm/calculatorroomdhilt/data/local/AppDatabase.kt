package com.mvvm.calculatorroomdhilt.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.mvvm.calculatorroomdhilt.data.local.dao.OperationDao
import com.mvvm.calculatorroomdhilt.data.local.entity.OperationEntity

@Database(entities = [OperationEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun operationDao(): OperationDao
}
