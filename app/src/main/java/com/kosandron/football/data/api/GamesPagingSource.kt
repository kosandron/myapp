package com.kosandron.football.data.api

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.kosandron.football.domain.models.Game
import retrofit2.HttpException
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import javax.inject.Inject

class GamesPagingSource @Inject constructor(
    private val newsApi: GamesAPI
) : PagingSource<Int, Game>() {
    override fun getRefreshKey(state: PagingState<Int, Game>): Int? {
        val anchorPosition = state.anchorPosition ?: return null
        val anchorPage = state.closestPageToPosition(anchorPosition) ?: return null
        return anchorPage.prevKey?.plus(1) ?: anchorPage.nextKey?.minus(1)
    }

    @RequiresApi(Build.VERSION_CODES.O)
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Game> {
        val page: Int = params.key ?: 1
        val pageSize: Int = params.loadSize

        Log.d("test", page.toString())
        Log.d("test", pageSize.toString())
        Log.d("test", LocalDateTime.now().format(DateTimeFormatter.ISO_DATE).toString())
        Log.d("test", LocalDateTime.now().plusDays(2).format(DateTimeFormatter.ISO_DATE).toString())
        val response = newsApi.getGames(offset = (page - 1) * pageSize,
            limit = pageSize,
            from = LocalDateTime.now().format(DateTimeFormatter.ISO_DATE_TIME).toString(),
            to = LocalDateTime.now().plusDays(2).format(DateTimeFormatter.ISO_DATE_TIME).toString())

        Log.d("test", response.isSuccessful.toString())
        Log.d("test", response.message())
        Log.d("test", response.body().toString())
        Log.d("test", response.code().toString())
        Log.d("test", response.raw().message().toString())
        Log.d("test", response.raw().body().toString())
        if (response.isSuccessful) {
            Log.d("test", response.body()?.data?.size.toString())
            val games = checkNotNull(response.body()).data.map { dto -> dto.toGame() }
            val nextKey = if (games.size < pageSize) null else page + 1
            val prevKey = if (page == 1) null else page - 1
            return LoadResult.Page(games, prevKey, nextKey)
        } else {
            return LoadResult.Error(HttpException(response))
        }
    }
}