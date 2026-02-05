package com.kosandron.football.di

import com.kosandron.football.domain.repositories.GamesRepository
import com.kosandron.football.domain.usecases.GetGamesUseCase
import com.kosandron.football.presentation.GamesViewModel
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
class PresentationModule {
    @Provides
    fun provideUseCase(repository: GamesRepository) = GetGamesUseCase(repository)

    @Provides
    fun provideGamesVm(useCase: GetGamesUseCase) = GamesViewModel(useCase)

    @Provides
    fun provideGamesVmFactory(vm: GamesViewModel) = GamesViewModel.Factory(vm)

}