package com.rehan.androidgraphqllearning.presentation.countrylist

import com.rehan.androidgraphqllearning.domain.model.Country

data class CountryListUiState(
    val isLoading: Boolean = false,
    val countries: List<Country> = emptyList(),
    val error: String? = null
)