package com.bminituner.data.local.room.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ecus")
data class EcuEntity(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val model: String,
    val ecu: String,
    val pinout: String // JSON or string for pinouts
)