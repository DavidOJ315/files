package com.bminituner.data.repository

import com.bminituner.data.local.room.dao.TuningMapDao
import com.bminituner.domain.model.TuningMap
import com.bminituner.domain.repository.TuningMapRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TuningMapRepositoryImpl(private val tuningMapDao: TuningMapDao) : TuningMapRepository {
    override fun getAllTuningMaps(): Flow<List<TuningMap>> {
        return tuningMapDao.getAll().map { entities ->
            entities.map { entity ->
                TuningMap(
                    map = entity.map,
                    hpGain = entity.hpGain,
                    nmGain = entity.nmGain
                )
            }
        }
    }
}