package com.kosandron.football.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.kosandron.football.BuildConfig
import com.kosandron.football.domain.models.Game
import com.kosandron.football.domain.usecases.GetGamesUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

class GamesViewModel @Inject constructor(
    private val useCase: GetGamesUseCase
) : ViewModel() {
    val games: StateFlow<PagingData<Game>> = Pager(
        PagingConfig(pageSize = BuildConfig.PAGE_SIZE, enablePlaceholders = false)
    ) {
        useCase.execute()
    }.flow.stateIn(viewModelScope, SharingStarted.Lazily, PagingData.empty())

    class Factory @Inject constructor(
        private val viewModel: GamesViewModel
    ) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return viewModel as T
        }
    }
}