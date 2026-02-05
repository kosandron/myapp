package com.kosandron.football.di

import com.kosandron.football.data.api.repositories.GamesRepositoryImpl
import com.kosandron.football.domain.repositories.GamesRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface DataModule {
    @Binds
    fun bindsGamesRepository(implementation: GamesRepositoryImpl): GamesRepository
}