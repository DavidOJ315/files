package com.bminituner.data.repository

import com.bminituner.data.local.room.dao.UserProgressDao
import com.bminituner.domain.model.UserProgress
import com.bminituner.domain.repository.UserProgressRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class UserProgressRepositoryImpl(private val userProgressDao: UserProgressDao) : UserProgressRepository {
    override fun getUserProgress(): Flow<UserProgress> {
        return userProgressDao.get().map { entity ->
            UserProgress(
                userId = entity.userId,
                progress = entity.progress,
                badges = entity.badges
            )
        }
    }
}