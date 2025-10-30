package com.bminituner.domain.model

data class UserProgress(
    val userId: String = "default",
    val progress: Int,
    val badges: String
)