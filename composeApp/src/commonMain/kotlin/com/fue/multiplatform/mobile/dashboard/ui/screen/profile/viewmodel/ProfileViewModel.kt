package com.fue.multiplatform.mobile.dashboard.ui.screen.profile.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.fue.multiplatform.mobile.dashboard.ui.screen.profile.uistate.ProfileUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class ProfileViewModel(
    savedStateHandle: SavedStateHandle
): ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState = _uiState.asStateFlow()

    val message = savedStateHandle.get<String>("msg")?:"msg is null"

    fun init(){
        _uiState.value = _uiState.value.copy(
            message = message
        )
    }

}