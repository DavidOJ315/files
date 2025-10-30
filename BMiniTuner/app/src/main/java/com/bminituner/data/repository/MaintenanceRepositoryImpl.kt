package com.bminituner.data.repository

import com.bminituner.data.local.room.dao.MaintenanceDao
import com.bminituner.domain.model.Maintenance
import com.bminituner.domain.repository.MaintenanceRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class MaintenanceRepositoryImpl(private val maintenanceDao: MaintenanceDao) : MaintenanceRepository {
    override fun getAllMaintenance(): Flow<List<Maintenance>> {
        return maintenanceDao.getAll().map { entities ->
            entities.map { entity ->
                Maintenance(
                    id = entity.id,
                    model = entity.model,
                    engine = entity.engine,
                    interval = entity.interval
                )
            }
        }
    }

    override fun getMaintenanceByModel(model: String): Flow<List<Maintenance>> {
        return maintenanceDao.getByModel(model).map { entities ->
            entities.map { entity ->
                Maintenance(
                    id = entity.id,
                    model = entity.model,
                    engine = entity.engine,
                    interval = entity.interval
                )
            }
        }
    }
}