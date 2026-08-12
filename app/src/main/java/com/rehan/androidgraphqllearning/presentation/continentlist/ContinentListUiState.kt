package com.rehan.androidgraphqllearning.presentation.continentlist

import com.rehan.androidgraphqllearning.domain.model.Continent

data class ContinentListUiState(
    val isLoading: Boolean = false,
    val continents: List<Continent> = emptyList(),
    val error: String? = null
)