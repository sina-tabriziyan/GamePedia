package com.sina.game.data.di

import com.sina.game.data.repository.GameRepositoryImpl
import com.sina.game.domain.respository.GameRepository
import org.koin.dsl.module

fun getGameDataModule() = module {
    factory<GameRepository> { GameRepositoryImpl(apiService = get()) }
}