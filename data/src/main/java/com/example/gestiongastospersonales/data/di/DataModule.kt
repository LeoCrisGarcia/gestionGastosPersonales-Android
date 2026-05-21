package com.example.gestiongastospersonales.data.di

import android.content.Context
import androidx.room.Room
import com.example.gestiongastospersonales.core.network.ApiConstants
import com.example.gestiongastospersonales.data.local.AppDatabase
import com.example.gestiongastospersonales.data.local.dao.CategoryDao
import com.example.gestiongastospersonales.data.local.dao.ExpenseDao
import com.example.gestiongastospersonales.data.remote.api.AuthApi
import com.example.gestiongastospersonales.data.remote.api.CategoryApi
import com.example.gestiongastospersonales.data.remote.api.ExpenseApi
import com.example.gestiongastospersonales.data.remote.api.StatisticsApi
import com.example.gestiongastospersonales.data.repository.AuthRepositoryImpl
import com.example.gestiongastospersonales.data.repository.CategoryRepositoryImpl
import com.example.gestiongastospersonales.data.repository.ExpenseRepositoryImpl
import com.example.gestiongastospersonales.domain.repository.AuthRepository
import com.example.gestiongastospersonales.domain.repository.CategoryRepository
import com.example.gestiongastospersonales.domain.repository.ExpenseRepository
import com.example.gestiongastospersonales.domain.repository.StatisticsRepository
import com.example.gestiongastospersonales.data.repository.StatisticsRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "gestion_gastos.db",
        ).build()
    }

    @Provides
    fun provideExpenseDao(db: AppDatabase): ExpenseDao = db.expenseDao()

    @Provides
    fun provideCategoryDao(db: AppDatabase): CategoryDao = db.categoryDao()

    @Provides
    @Singleton
    fun provideAuthApi(retrofit: Retrofit): AuthApi = retrofit.create(AuthApi::class.java)

    @Provides
    @Singleton
    fun provideExpenseApi(retrofit: Retrofit): ExpenseApi = retrofit.create(ExpenseApi::class.java)

    @Provides
    @Singleton
    fun provideCategoryApi(retrofit: Retrofit): CategoryApi = retrofit.create(CategoryApi::class.java)

    @Provides
    @Singleton
    fun provideStatisticsApi(retrofit: Retrofit): StatisticsApi = retrofit.create(StatisticsApi::class.java)

    @Provides
    @Singleton
    fun provideAuthRepository(impl: AuthRepositoryImpl): AuthRepository = impl

    @Provides
    @Singleton
    fun provideExpenseRepository(impl: ExpenseRepositoryImpl): ExpenseRepository = impl

    @Provides
    @Singleton
    fun provideCategoryRepository(impl: CategoryRepositoryImpl): CategoryRepository = impl

    @Provides
    @Singleton
    fun provideStatisticsRepository(impl: StatisticsRepositoryImpl): StatisticsRepository = impl
}
