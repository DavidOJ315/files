package com.bminituner.data.local.room.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tuning_maps")
data class TuningMapEntity(
    @PrimaryKey val map: String,
    val hpGain: Int,
    val nmGain: Int
)