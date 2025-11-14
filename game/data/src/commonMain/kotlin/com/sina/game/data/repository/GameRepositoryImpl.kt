package com.sina.game.data.repository

import com.sina.corenetwork.api.ApiService
import com.sina.game.data.mapper.toDomainListGames
import com.sina.game.domain.model.Game
import com.sina.game.domain.respository.GameRepository

class GameRepositoryImpl(
    private val apiService: ApiService
) : GameRepository {
    override suspend fun getGames(): Result<List<Game>> {
        val result = apiService.getGames()
        return if (result.isSuccess)
            Result.success(result.getOrThrow().results.toDomainListGames())
        else
            Result.failure(result.exceptionOrNull()!!)
    }
}