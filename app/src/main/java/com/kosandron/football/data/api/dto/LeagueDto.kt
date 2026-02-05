package com.kosandron.football.data.api.dto

import com.kosandron.football.domain.models.League

data class LeagueDto(
    val id: Int?,
    val name: String?,
    val country: CountryDto?
) {
    fun toLeague() = League(
        id = id,
        name = name,
        country = country?.toCountry()
    )
}
