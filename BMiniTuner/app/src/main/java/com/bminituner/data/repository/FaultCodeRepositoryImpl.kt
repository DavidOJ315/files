package com.bminituner.data.repository

import com.bminituner.data.local.room.dao.FaultCodeDao
import com.bminituner.domain.model.FaultCode
import com.bminituner.domain.repository.FaultCodeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FaultCodeRepositoryImpl(private val faultCodeDao: FaultCodeDao) : FaultCodeRepository {
    override fun getAllFaultCodes(): Flow<List<FaultCode>> {
        return faultCodeDao.getAll().map { entities ->
            entities.map { entity ->
                FaultCode(
                    code = entity.code,
                    description = entity.description,
                    solution = entity.solution
                )
            }
        }
    }
}