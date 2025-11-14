package com.sina.gamepedia

import androidx.compose.runtime.Composable
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.Navigator
import com.sina.game.GameScreen

object GameScreenRoute : Screen {
    @Composable
    override fun Content() {
        GameScreen()
    }
}

@Composable
fun App() {
    Navigator(GameScreenRoute)
}
