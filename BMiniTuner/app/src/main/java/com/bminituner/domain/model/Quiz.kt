package com.bminituner.domain.model

data class Quiz(
    val id: Int,
    val guideId: Int,
    val question: String,
    val answer: String
)