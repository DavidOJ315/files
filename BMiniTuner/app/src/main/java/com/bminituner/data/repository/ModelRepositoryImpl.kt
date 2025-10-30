package com.bminituner.data.repository

import com.bminituner.data.local.room.dao.ModelDao
import com.bminituner.domain.model.Model
import com.bminituner.domain.repository.ModelRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ModelRepositoryImpl(private val modelDao: ModelDao) : ModelRepository {
    override fun getAllModels(): Flow<List<Model>> {
        return modelDao.getAll().map { entities ->
            entities.map { entity ->
                Model(
                    model = entity.model,
                    engine = entity.engine,
                    dimensions = entity.dimensions,
                    weight = entity.weight,
                    years = entity.years,
                    platform = entity.platform
                )
            }
        }
    }
}