package com.bminituner.data.repository

import com.bminituner.data.local.room.dao.GuideDao
import com.bminituner.domain.model.Guide
import com.bminituner.domain.repository.GuideRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GuideRepositoryImpl(private val guideDao: GuideDao) : GuideRepository {
    override fun getAllGuides(): Flow<List<Guide>> {
        return guideDao.getAll().map { entities ->
            entities.map { entity ->
                Guide(
                    id = entity.id,
                    title = entity.title
                )
            }
        }
    }
}