package com.bminituner.data.local.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.bminituner.data.local.room.entities.ModGuideEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ModGuideDao {
    @Query("SELECT * FROM mod_guides")
    fun getAll(): Flow<List<ModGuideEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(modGuides: List<ModGuideEntity>)
}