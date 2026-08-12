package com.rehan.androidgraphqllearning.data.repository

import com.apollographql.apollo.ApolloClient
import com.apollographql.apollo.exception.ApolloException
import com.rehan.androidgraphqllearning.data.mapper.toDomain
import com.rehan.androidgraphqllearning.domain.model.Continent
import com.rehan.androidgraphqllearning.domain.model.Country
import com.rehan.androidgraphqllearning.domain.repository.ContinentRepository
import com.rehan.androidgraphqllearning.domain.util.Result
import com.rehan.androidgraphqllearning.graphql.GetContinentCountriesQuery
import com.rehan.androidgraphqllearning.graphql.GetContinentsQuery
import javax.inject.Inject

class ContinentRepositoryImpl @Inject constructor(
    private val apolloClient: ApolloClient
) : ContinentRepository {

    override suspend fun getContinents(): Result<List<Continent>> {
        return try {
            val response = apolloClient.query(GetContinentsQuery()).execute()

            if (response.hasErrors()) {
                Result.Error(response.errors?.firstOrNull()?.message ?: "Unknown GraphQL error")
            } else {
                val continents = response.data?.continents?.map { it.toDomain() } ?: emptyList()
                Result.Success(continents)
            }
        } catch (e: ApolloException) {
            Result.Error(e.message ?: "Network error")
        }
    }

    override suspend fun getCountriesByContinent(continentCode: String): Result<List<Country>> {
        return try {
            val response = apolloClient
                .query(GetContinentCountriesQuery(continentCode))
                .execute()

            if (response.hasErrors()) {
                Result.Error(response.errors?.firstOrNull()?.message ?: "Unknown GraphQL error")
            } else {
                val countries = response.data?.continent?.countries?.map { it.toDomain() } ?: emptyList()
                Result.Success(countries)
            }
        } catch (e: ApolloException) {
            Result.Error(e.message ?: "Network error")
        }
    }
}