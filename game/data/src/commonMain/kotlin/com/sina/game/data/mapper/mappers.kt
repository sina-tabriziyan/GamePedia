package com.sina.game.data.mapper

import com.sina.corenetwork.model.Result
import com.sina.game.domain.model.Game

fun List<Result>.toDomainListGames(): List<Game> = map {
    Game(
        id = it.id,
        name = it.name,
        imageUrl = it.background_image
    )
}