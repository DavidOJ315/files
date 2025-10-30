package com.bminituner.domain.model

data class Step(
    val id: Int,
    val guideId: Int,
    val stepNumber: Int,
    val description: String
)