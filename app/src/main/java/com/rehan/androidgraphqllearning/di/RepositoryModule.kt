package com.rehan.androidgraphqllearning.di

import com.rehan.androidgraphqllearning.data.repository.ContinentRepositoryImpl
import com.rehan.androidgraphqllearning.domain.repository.ContinentRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindContinentRepository(
        impl: ContinentRepositoryImpl
    ): ContinentRepository
}