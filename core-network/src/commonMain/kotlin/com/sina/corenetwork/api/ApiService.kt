package com.sina.corenetwork.api

import com.sina.corenetwork.model.GameResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.http.parameters

class ApiService(
    val httpClient: HttpClient
) {
    suspend fun getGames(): Result<GameResponse> {
        return try {
            Result.success(
                httpClient.get("api/games") {
                    url {
                        parameter("key", "b6c1f1252ec74a019184906164cd6658")
                    }
                }.body<GameResponse>()
            )
        } catch (e: Exception) {
            e.printStackTrace()
            Result.failure(e)
        }
    }
}