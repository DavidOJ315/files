package com.bminituner.data.local.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.bminituner.data.local.room.entities.FaultCodeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FaultCodeDao {
    @Query("SELECT * FROM fault_codes")
    fun getAll(): Flow<List<FaultCodeEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(codes: List<FaultCodeEntity>)
}