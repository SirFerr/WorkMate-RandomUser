package com.example.workmate_randomuser.data.remote

import com.example.workmate_randomuser.data.remote.dto.RandomUserResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import javax.inject.Inject

class RandomUserApi @Inject constructor(
    private val client: HttpClient
) {

    suspend fun getRandomUser(gender: String?, nat: String?): RandomUserResponseDto {
        return client.get("https://randomuser.me/api/") {
            gender?.takeUnless { it == "any" }?.let { parameter("gender", it) }
            nat?.takeUnless { it == "any" }?.let { parameter("nat", it) }
        }.body()
    }
}
