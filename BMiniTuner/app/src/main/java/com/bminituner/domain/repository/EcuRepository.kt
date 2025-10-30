package com.bminituner.domain.repository

import com.bminituner.domain.model.Ecu
import kotlinx.coroutines.flow.Flow

interface EcuRepository {
    fun getAllEcus(): Flow<List<Ecu>>
}