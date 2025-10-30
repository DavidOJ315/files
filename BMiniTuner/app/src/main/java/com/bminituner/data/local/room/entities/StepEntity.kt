package com.bminituner.data.local.room.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(tableName = "steps", foreignKeys = [ForeignKey(entity = GuideEntity::class, parentColumns = ["id"], childColumns = ["guideId"])])
data class StepEntity(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val guideId: Int,
    val stepNumber: Int,
    val description: String
)