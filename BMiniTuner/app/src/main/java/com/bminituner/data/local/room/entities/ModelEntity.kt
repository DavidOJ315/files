package com.bminituner.data.local.room.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "models")
data class ModelEntity(
    @PrimaryKey val model: String,
    val engine: String,
    val dimensions: String,
    val weight: String,
    val years: String,
    val platform: String
)