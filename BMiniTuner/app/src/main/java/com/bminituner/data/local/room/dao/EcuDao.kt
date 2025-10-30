package com.bminituner.data.local.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.bminituner.data.local.room.entities.EcuEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface EcuDao {
    @Query("SELECT * FROM ecus")
    fun getAll(): Flow<List<EcuEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(ecus: List<EcuEntity>)
}