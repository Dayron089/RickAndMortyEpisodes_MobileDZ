package com.example.rickandmortyepisodes.domain.repository

import com.example.rickandmortyepisodes.domain.model.Episode

interface EpisodeRepository {
    suspend fun getEpisodes(page: Int = 1): List<Episode>
    suspend fun getEpisodeById(id: Int): Episode
}
