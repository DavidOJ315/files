package com.bminituner.domain.repository

import com.bminituner.domain.model.Maintenance
import kotlinx.coroutines.flow.Flow

interface MaintenanceRepository {
    fun getAllMaintenance(): Flow<List<Maintenance>>
    fun getMaintenanceByModel(model: String): Flow<List<Maintenance>>
}