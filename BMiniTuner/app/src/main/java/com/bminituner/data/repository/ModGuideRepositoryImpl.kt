package com.bminituner.data.repository

import com.bminituner.data.local.room.dao.ModGuideDao
import com.bminituner.domain.model.ModGuide
import com.bminituner.domain.repository.ModGuideRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ModGuideRepositoryImpl(private val modGuideDao: ModGuideDao) : ModGuideRepository {
    override fun getAllModGuides(): Flow<List<ModGuide>> {
        return modGuideDao.getAll().map { entities ->
            entities.map { entity ->
                ModGuide(
                    id = entity.id,
                    title = entity.title,
                    description = entity.description
                )
            }
        }
    }
}