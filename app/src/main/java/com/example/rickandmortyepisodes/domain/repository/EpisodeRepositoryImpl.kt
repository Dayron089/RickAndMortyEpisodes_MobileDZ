package com.example.rickandmortyepisodes.domain.repository

import com.example.rickandmortyepisodes.data.remote.api.RickAndMortyApiService
import com.example.rickandmortyepisodes.data.remote.dto.toDomain
import com.example.rickandmortyepisodes.domain.model.Episode
import javax.inject.Inject

class EpisodeRepositoryImpl @Inject constructor(
    private val apiService: RickAndMortyApiService
) : EpisodeRepository {

    override suspend fun getEpisodes(page: Int): List<Episode> {
        val response = apiService.getEpisodes(page)
        return response.results.map { it.toDomain() }
    }

    override suspend fun getEpisodeById(id: Int): Episode {
        val dto = apiService.getEpisodeById(id)
        return dto.toDomain()
    }
}
