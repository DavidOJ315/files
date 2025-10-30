package com.bminituner.presentation.mechanics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import com.bminituner.domain.usecase.GetFaultCodesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MechanicsViewModel @Inject constructor(
    getFaultCodesUseCase: GetFaultCodesUseCase
) : ViewModel() {

    val faultCodes = getFaultCodesUseCase().asLiveData()
}