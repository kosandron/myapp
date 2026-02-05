package com.kosandron.football.data.api

import com.kosandron.football.data.api.dto.GamesResponseDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface GamesAPI {
    @GET("/games/list")
    suspend fun getGames(
        @Query("offset") offset: Int = 1,
        @Query("limit") limit: Int = 20,
        @Query("From") from: String,
        @Query("To") to: String
    ): Response<GamesResponseDto>
}