package com.sina.game.domain.usecase

import com.sina.game.domain.respository.GameRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class GetGameUsecCase(
    private val dispatchers: AppDispatchers,
    private val repository: GameRepository) {
    operator fun invoke() = flow {
        emit(repository.getGames())
    }.catch {
        emit(Result.failure(it))
    }.flowOn(dispatchers.io)
}

interface AppDispatchers {
    val io: CoroutineDispatcher
    val default: CoroutineDispatcher
}

