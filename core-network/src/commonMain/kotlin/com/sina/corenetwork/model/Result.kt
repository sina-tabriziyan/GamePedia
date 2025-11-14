package com.sina.corenetwork.model

import kotlinx.serialization.Serializable


@Serializable
data class Result(
    val background_image: String,
    val id: Int,
    val name: String,
)