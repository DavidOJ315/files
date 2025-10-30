package com.bminituner.di

import com.bminituner.data.local.room.dao.*
import com.bminituner.data.repository.*
import com.bminituner.domain.repository.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideFaultCodeRepository(faultCodeDao: FaultCodeDao): FaultCodeRepository {
        return FaultCodeRepositoryImpl(faultCodeDao)
    }

    @Provides
    @Singleton
    fun provideMaintenanceRepository(maintenanceDao: MaintenanceDao): MaintenanceRepository {
        return MaintenanceRepositoryImpl(maintenanceDao)
    }

    @Provides
    @Singleton
    fun provideGuideRepository(guideDao: GuideDao): GuideRepository {
        return GuideRepositoryImpl(guideDao)
    }

    @Provides
    @Singleton
    fun provideModelRepository(modelDao: ModelDao): ModelRepository {
        return ModelRepositoryImpl(modelDao)
    }

    @Provides
    @Singleton
    fun provideEcuRepository(ecuDao: EcuDao): EcuRepository {
        return EcuRepositoryImpl(ecuDao)
    }

    @Provides
    @Singleton
    fun provideTuningMapRepository(tuningMapDao: TuningMapDao): TuningMapRepository {
        return TuningMapRepositoryImpl(tuningMapDao)
    }

    @Provides
    @Singleton
    fun provideModGuideRepository(modGuideDao: ModGuideDao): ModGuideRepository {
        return ModGuideRepositoryImpl(modGuideDao)
    }

    @Provides
    @Singleton
    fun provideUserProgressRepository(userProgressDao: UserProgressDao): UserProgressRepository {
        return UserProgressRepositoryImpl(userProgressDao)
    }

    @Provides
    @Singleton
    fun provideCarRepository(carDao: CarDao): CarRepository {
        return CarRepositoryImpl(carDao)
    }
}