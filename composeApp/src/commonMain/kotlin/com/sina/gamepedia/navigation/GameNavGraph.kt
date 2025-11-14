package com.sina.gamepedia.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.sina.game.GameScreen

object GameNavGraph : BaseNavGraph {
    override fun build(
        modifier: Modifier,
        navHostController: NavHostController,
        navGraphBuilder: NavGraphBuilder
    ) {
        navGraphBuilder.navigation(
            route = Dest.Root.route,
            startDestination = Dest.Root.route
        ){
            composable(route = Dest.Game.route){
                GameScreen(modifier = Modifier.fillMaxSize()) {

                }
            }
        }
    }

    sealed class Dest(val route: String) {
        data object Root : Dest("/game-root")
        data object Game : Dest("/game")
    }


}