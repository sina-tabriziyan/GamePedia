package com.sina.domain.dispatchers

import com.sina.game.domain.usecase.AppDispatchers
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers

actual class AppDispatchersImpl : AppDispatchers {
    actual override val io: CoroutineDispatcher = Dispatchers.Default
    actual override val default: CoroutineDispatcher = Dispatchers.Default
}