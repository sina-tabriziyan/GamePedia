package com.sina.domain.dispatchers

import com.sina.game.domain.usecase.AppDispatchers
import kotlinx.coroutines.CoroutineDispatcher

expect class AppDispatchersImpl : AppDispatchers {
    override val io: CoroutineDispatcher
    override val default: CoroutineDispatcher
}