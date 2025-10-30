package com.bminituner.data.local.room.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "fault_codes")
data class FaultCodeEntity(
    @PrimaryKey val code: String,
    val description: String,
    val solution: String
)