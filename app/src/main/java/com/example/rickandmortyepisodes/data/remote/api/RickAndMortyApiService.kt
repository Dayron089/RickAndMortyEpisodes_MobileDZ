package com.example.rickandmortyepisodes.data.remote.api

import com.example.rickandmortyepisodes.data.remote.dto.EpisodeDto
import com.example.rickandmortyepisodes.data.remote.dto.EpisodeListResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RickAndMortyApiService {

    @GET("episode")
    suspend fun getEpisodes(
        @Query("page") page: Int = 1
    ): EpisodeListResponseDto

    @GET("episode/{id}")
    suspend fun getEpisodeById(
        @Path("id") id: Int
    ): EpisodeDto
}
