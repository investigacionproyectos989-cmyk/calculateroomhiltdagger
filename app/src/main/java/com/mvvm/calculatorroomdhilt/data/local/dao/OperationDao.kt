package com.mvvm.calculatorroomdhilt.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.mvvm.calculatorroomdhilt.data.local.entity.OperationEntity
import kotlinx.coroutines.flow.Flow


 // OperationDao.kt
@Dao
interface OperationDao {
     @Query("SELECT * FROM operations ORDER BY id DESC")
     fun getAllOperations(): Flow<List<OperationEntity>>

     @Insert(onConflict = OnConflictStrategy.REPLACE)
     suspend fun insertOperation(operation: OperationEntity)

     @Query("DELETE FROM operations")
     suspend fun clearOperations()
 }

