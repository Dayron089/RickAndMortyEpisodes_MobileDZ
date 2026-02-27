package com.example.rickandmortyepisodes.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.rickandmortyepisodes.ui.detail.EpisodeDetailScreen
import com.example.rickandmortyepisodes.ui.list.EpisodeListScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.EpisodeList.route
    ) {
        composable(route = Screen.EpisodeList.route) {
            EpisodeListScreen(
                onEpisodeClick = { episodeId, episodeIds ->
                    navController.navigate(
                        Screen.EpisodeDetail.createRoute(episodeId, episodeIds)
                    )
                }
            )
        }

        composable(
            route = Screen.EpisodeDetail.route,
            arguments = listOf(
                navArgument("episodeId") { type = NavType.IntType },
                navArgument("episodeIds") { type = NavType.StringType }
            )
        ) {
            EpisodeDetailScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
