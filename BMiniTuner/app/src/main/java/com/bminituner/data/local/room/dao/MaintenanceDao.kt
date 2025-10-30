package com.bminituner.data.local.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.bminituner.data.local.room.entities.MaintenanceEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MaintenanceDao {
    @Query("SELECT * FROM maintenance")
    fun getAll(): Flow<List<MaintenanceEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(maintenances: List<MaintenanceEntity>)

    @Query("SELECT * FROM maintenance WHERE model = :model")
    fun getByModel(model: String): Flow<List<MaintenanceEntity>>
}