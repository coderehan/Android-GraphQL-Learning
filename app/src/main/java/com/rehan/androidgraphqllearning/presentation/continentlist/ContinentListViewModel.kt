package com.rehan.androidgraphqllearning.presentation.continentlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rehan.androidgraphqllearning.domain.usecase.GetContinentsUseCase
import com.rehan.androidgraphqllearning.domain.util.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ContinentListViewModel @Inject constructor(
    private val getContinentsUseCase: GetContinentsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ContinentListUiState())
    val uiState: StateFlow<ContinentListUiState> = _uiState.asStateFlow()

    init {
        loadContinents()
    }

    fun loadContinents() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)

            when (val result = getContinentsUseCase()) {
                is Result.Success -> _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    continents = result.data
                )
                is Result.Error -> _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = result.message
                )
            }
        }
    }
}