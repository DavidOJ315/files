package com.bminituner.domain.repository

import com.bminituner.domain.model.ModGuide
import kotlinx.coroutines.flow.Flow

interface ModGuideRepository {
    fun getAllModGuides(): Flow<List<ModGuide>>
}