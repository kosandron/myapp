package com.kosandron.football.domain.models

data class Game(
    val id: Int?,
    val date: String?,
    val homeTeam: Team?,
    val awayTeam: Team?,
    val season: Season?,
)