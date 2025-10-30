package com.bminituner.domain.repository

import com.bminituner.domain.model.Guide
import kotlinx.coroutines.flow.Flow

interface GuideRepository {
    fun getAllGuides(): Flow<List<Guide>>
}