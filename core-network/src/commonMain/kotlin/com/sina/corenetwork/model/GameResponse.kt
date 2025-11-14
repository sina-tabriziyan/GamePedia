package com.sina.corenetwork.model

import kotlinx.serialization.Serializable

@Serializable
data class GameResponse(
    val results: List<Result>,
)