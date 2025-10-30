package com.bminituner.domain.model

data class Maintenance(
    val id: Int = 0,
    val model: String,
    val engine: String,
    val interval: String
)