package com.sina.game.domain.respository

import com.sina.game.domain.model.Game

interface GameRepository {
    suspend fun getGames(): Result<List<Game>>
}