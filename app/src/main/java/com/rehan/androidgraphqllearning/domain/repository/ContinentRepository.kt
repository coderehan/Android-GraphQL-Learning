package com.rehan.androidgraphqllearning.domain.repository

import com.rehan.androidgraphqllearning.domain.model.Continent
import com.rehan.androidgraphqllearning.domain.model.Country
import com.rehan.androidgraphqllearning.domain.util.Result

interface ContinentRepository {
    suspend fun getContinents(): Result<List<Continent>>
    suspend fun getCountriesByContinent(continentCode: String): Result<List<Country>>
}