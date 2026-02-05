package com.kosandron.football.data.api.dto

import com.kosandron.football.domain.models.Team

data class TeamDto(
    val id: Int?,
    val name: String?,
    val flashId: String?,
    val country: CountryDto?
) {
    fun toTeam() = Team(
        id = id,
        name  = name,
        flashId = flashId,
        country = country?.toCountry()
    )
}
