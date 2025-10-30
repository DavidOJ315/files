package com.bminituner.di

import com.bminituner.data.local.room.AppDatabase
import com.bminituner.data.local.room.dao.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    @Provides
    fun provideFaultCodeDao(appDatabase: AppDatabase): FaultCodeDao = appDatabase.faultCodeDao()

    @Provides
    fun provideMaintenanceDao(appDatabase: AppDatabase): MaintenanceDao = appDatabase.maintenanceDao()

    @Provides
    fun provideGuideDao(appDatabase: AppDatabase): GuideDao = appDatabase.guideDao()

    @Provides
    fun provideModelDao(appDatabase: AppDatabase): ModelDao = appDatabase.modelDao()

    @Provides
    fun provideEcuDao(appDatabase: AppDatabase): EcuDao = appDatabase.ecuDao()

    @Provides
    fun provideTuningMapDao(appDatabase: AppDatabase): TuningMapDao = appDatabase.tuningMapDao()

    @Provides
    fun provideModGuideDao(appDatabase: AppDatabase): ModGuideDao = appDatabase.modGuideDao()

    @Provides
    fun provideUserProgressDao(appDatabase: AppDatabase): UserProgressDao = appDatabase.userProgressDao()

    @Provides
    fun provideCarDao(appDatabase: AppDatabase): CarDao = appDatabase.carDao()
}