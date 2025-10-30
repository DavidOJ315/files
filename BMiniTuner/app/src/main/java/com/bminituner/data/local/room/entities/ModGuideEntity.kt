package com.bminituner.data.local.room.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "mod_guides")
data class ModGuideEntity(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val title: String,
    val description: String
)