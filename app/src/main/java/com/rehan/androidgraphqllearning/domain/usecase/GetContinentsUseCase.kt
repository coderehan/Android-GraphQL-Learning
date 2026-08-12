package com.rehan.androidgraphqllearning.domain.usecase

import com.rehan.androidgraphqllearning.domain.model.Continent
import com.rehan.androidgraphqllearning.domain.repository.ContinentRepository
import com.rehan.androidgraphqllearning.domain.util.Result
import javax.inject.Inject

class GetContinentsUseCase @Inject constructor(
    private val repository: ContinentRepository
) {
    suspend operator fun invoke(): Result<List<Continent>> = repository.getContinents()
}