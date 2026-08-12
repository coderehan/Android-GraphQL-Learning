package com.rehan.androidgraphqllearning.data.mapper

import com.rehan.androidgraphqllearning.domain.model.Continent
import com.rehan.androidgraphqllearning.domain.model.Country
import com.rehan.androidgraphqllearning.graphql.GetContinentCountriesQuery
import com.rehan.androidgraphqllearning.graphql.GetContinentsQuery

fun GetContinentsQuery.Continent.toDomain(): Continent =
    Continent(code = code, name = name)

fun GetContinentCountriesQuery.Country.toDomain(): Country =
    Country(code = code, name = name, emoji = emoji, capital = capital)