package com.bminituner.domain.repository

import com.bminituner.domain.model.UserProgress
import kotlinx.coroutines.flow.Flow

interface UserProgressRepository {
    fun getUserProgress(): Flow<UserProgress>
}