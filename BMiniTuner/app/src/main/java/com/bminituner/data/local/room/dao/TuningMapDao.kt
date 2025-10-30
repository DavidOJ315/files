package com.bminituner.data.local.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.bminituner.data.local.room.entities.TuningMapEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TuningMapDao {
    @Query("SELECT * FROM tuning_maps")
    fun getAll(): Flow<List<TuningMapEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(tuningMaps: List<TuningMapEntity>)
}