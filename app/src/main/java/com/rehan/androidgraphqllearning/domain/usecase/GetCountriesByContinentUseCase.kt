package com.rehan.androidgraphqllearning.domain.usecase

import com.rehan.androidgraphqllearning.domain.model.Country
import com.rehan.androidgraphqllearning.domain.repository.ContinentRepository
import com.rehan.androidgraphqllearning.domain.util.Result
import javax.inject.Inject

class GetCountriesByContinentUseCase @Inject constructor(
    private val repository: ContinentRepository
) {
    suspend operator fun invoke(continentCode: String): Result<List<Country>> =
        repository.getCountriesByContinent(continentCode)
}