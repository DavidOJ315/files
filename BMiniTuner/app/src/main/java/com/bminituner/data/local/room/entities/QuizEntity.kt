package com.bminituner.data.local.room.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(tableName = "quizzes", foreignKeys = [ForeignKey(entity = GuideEntity::class, parentColumns = ["id"], childColumns = ["guideId"])])
data class QuizEntity(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val guideId: Int,
    val question: String,
    val answer: String
)