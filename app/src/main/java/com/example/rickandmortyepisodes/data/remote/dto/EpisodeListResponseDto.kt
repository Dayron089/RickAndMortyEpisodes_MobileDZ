package com.example.rickandmortyepisodes.data.remote.dto

import com.google.gson.annotations.SerializedName

data class EpisodeListResponseDto(
    @SerializedName("info") val info: InfoDto,
    @SerializedName("results") val results: List<EpisodeDto>
)
