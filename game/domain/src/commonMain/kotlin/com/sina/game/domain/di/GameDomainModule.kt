package com.sina.game.domain.di

import com.sina.game.domain.usecase.GetGameUsecCase
import org.koin.dsl.module

fun getGameDomainModule() = module {
    factory { GetGameUsecCase(get(), get()) }
}