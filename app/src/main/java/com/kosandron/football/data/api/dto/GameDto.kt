package com.kosandron.football.data.api.dto

import com.kosandron.football.domain.models.Game

data class GameDto(
    val id: Int?,
    val date: String?,
    val homeTeam: TeamDto?,
    val awayTeam: TeamDto?,
    val season: SeasonDto?,
) {
    fun toGame() = Game(
        id = id,
        date = date,
        homeTeam = homeTeam?.toTeam(),
        awayTeam = awayTeam?.toTeam(),
        season = season?.toSeason(),
    )
}