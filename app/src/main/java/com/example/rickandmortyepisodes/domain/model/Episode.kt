package com.example.rickandmortyepisodes.domain.model

data class Episode(
    val id: Int,
    val name: String,
    val airDate: String,
    val episodeCode: String,
    val characterCount: Int,
    val url: String,
    val created: String
)
