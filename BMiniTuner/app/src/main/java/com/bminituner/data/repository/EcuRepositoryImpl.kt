package com.bminituner.data.repository

import com.bminituner.data.local.room.dao.EcuDao
import com.bminituner.domain.model.Ecu
import com.bminituner.domain.repository.EcuRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class EcuRepositoryImpl(private val ecuDao: EcuDao) : EcuRepository {
    override fun getAllEcus(): Flow<List<Ecu>> {
        return ecuDao.getAll().map { entities ->
            entities.map { entity ->
                Ecu(
                    id = entity.id,
                    model = entity.model,
                    ecu = entity.ecu,
                    pinout = entity.pinout
                )
            }
        }
    }
}