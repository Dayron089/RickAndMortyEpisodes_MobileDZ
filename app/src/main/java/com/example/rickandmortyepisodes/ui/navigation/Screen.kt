package com.example.rickandmortyepisodes.ui.navigation

sealed class Screen(val route: String) {
    data object EpisodeList : Screen("episode_list")
    data object EpisodeDetail : Screen("episode_detail/{episodeId}/{episodeIds}") {
        fun createRoute(episodeId: Int, episodeIds: List<Int>): String {
            val idsString = episodeIds.joinToString(",")
            return "episode_detail/$episodeId/$idsString"
        }
    }
}
