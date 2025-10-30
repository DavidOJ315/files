package com.bminituner.domain.usecase

import com.bminituner.domain.model.FaultCode
import com.bminituner.domain.repository.FaultCodeRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetFaultCodesUseCase @Inject constructor(
    private val repository: FaultCodeRepository
) {
    operator fun invoke(): Flow<List<FaultCode>> {
        return repository.getAllFaultCodes()
    }
}