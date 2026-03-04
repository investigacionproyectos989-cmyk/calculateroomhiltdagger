package com.mvvm.calculatorroomdhilt.di

import android.content.Context
import androidx.room.Room
import com.mvvm.calculatorroomdhilt.data.local.AppDatabase
import com.mvvm.calculatorroomdhilt.data.local.dao.OperationDao
import com.mvvm.calculatorroomdhilt.data.repository.OperationRepositoryImpl
import com.mvvm.calculatorroomdhilt.domain.repository.OperationRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

// AppModule.kt
@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides @Singleton
    fun provideDatabase(@ApplicationContext context: Context) =
        Room.databaseBuilder(context, AppDatabase::class.java, "calculator_db").build()

    @Provides fun provideDao(db: AppDatabase): OperationDao = db.operationDao()

    @Provides @Singleton
    fun provideRepository(dao: OperationDao): OperationRepository = OperationRepositoryImpl(dao)
}