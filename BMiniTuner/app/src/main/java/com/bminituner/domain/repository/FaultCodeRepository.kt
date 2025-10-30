package com.bminituner.domain.repository

import com.bminituner.domain.model.FaultCode
import kotlinx.coroutines.flow.Flow

interface FaultCodeRepository {
    fun getAllFaultCodes(): Flow<List<FaultCode>>
}