package com.kosandron.football.domain.repositories

import androidx.paging.PagingSource
import com.kosandron.football.domain.models.Game

interface GamesRepository {
    fun getGames() : PagingSource<Int, Game>
}