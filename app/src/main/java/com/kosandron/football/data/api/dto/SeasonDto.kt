package com.kosandron.football.data.api.dto

import com.kosandron.football.domain.models.Season

data class SeasonDto(
    val year: Int?,
    val league: LeagueDto?
) {
    fun toSeason() = Season(
        year = year,
        league = league?.toLeague()
    )
}