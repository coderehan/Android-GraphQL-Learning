package com.rehan.androidgraphqllearning.presentation.countrylist

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rehan.androidgraphqllearning.domain.usecase.GetCountriesByContinentUseCase
import com.rehan.androidgraphqllearning.domain.util.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CountryListViewModel @Inject constructor(
    private val getCountriesByContinentUseCase: GetCountriesByContinentUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val continentCode: String = checkNotNull(savedStateHandle["continentCode"])

    private val _uiState = MutableStateFlow(CountryListUiState())
    val uiState: StateFlow<CountryListUiState> = _uiState.asStateFlow()

    init {
        loadCountries()
    }

    fun loadCountries() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)

            when (val result = getCountriesByContinentUseCase(continentCode)) {
                is Result.Success -> _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    countries = result.data
                )
                is Result.Error -> _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = result.message
                )
            }
        }
    }
}