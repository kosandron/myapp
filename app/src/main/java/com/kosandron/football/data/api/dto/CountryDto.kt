package com.kosandron.football.data.api.dto

import com.kosandron.football.domain.models.Country

data class CountryDto(
    val code: String?,
    val name: String?,
) {
    fun toCountry() = Country(
        code = code,
        name = name,
    )
}