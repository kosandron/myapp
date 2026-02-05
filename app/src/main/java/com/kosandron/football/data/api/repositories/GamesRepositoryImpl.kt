package com.kosandron.football.data.api.repositories

import androidx.paging.PagingSource
import com.kosandron.football.data.api.GamesPagingSource
import com.kosandron.football.domain.models.Game
import com.kosandron.football.domain.repositories.GamesRepository
import javax.inject.Inject

class GamesRepositoryImpl @Inject constructor(
    private val gamesPagingSource: GamesPagingSource
) : GamesRepository {
    override fun getGames(): PagingSource<Int, Game> {
        return gamesPagingSource
    }
}