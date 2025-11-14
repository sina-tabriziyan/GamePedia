package com.sina.gamepedia

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform