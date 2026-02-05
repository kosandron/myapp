package com.kosandron.football.domain.usecases

import androidx.paging.PagingSource
import com.kosandron.football.domain.models.Game
import com.kosandron.football.domain.repositories.GamesRepository
import javax.inject.Inject

class GetGamesUseCase @Inject constructor(
    private val gamesRepository: GamesRepository
) {
     fun execute(): PagingSource<Int, Game> {
        return gamesRepository.getGames()
    }
}