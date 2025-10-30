package com.bminituner.domain.repository

import com.bminituner.domain.model.TuningMap
import kotlinx.coroutines.flow.Flow

interface TuningMapRepository {
    fun getAllTuningMaps(): Flow<List<TuningMap>>
}