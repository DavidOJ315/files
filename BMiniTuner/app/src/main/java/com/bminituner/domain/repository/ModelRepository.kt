package com.bminituner.domain.repository

import com.bminituner.domain.model.Model
import kotlinx.coroutines.flow.Flow

interface ModelRepository {
    fun getAllModels(): Flow<List<Model>>
}