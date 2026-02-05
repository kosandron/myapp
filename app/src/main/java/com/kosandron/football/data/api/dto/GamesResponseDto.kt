package com.kosandron.football.data.api.dto

data class GamesResponseDto(
    val status: String?,
    val count: Int?,
    val data:  List<GameDto>,
)