package com.larkes.pixsomove.feature.llm.auth

import com.larkes.pixsomove.config.AppConfig
import com.larkes.pixsomove.feature.llm.model.response.AuthResponse
import com.larkes.pixsomove.utils.generateUUID
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.http.ContentType
import io.ktor.http.contentType

class GigaChatAuthService(
    private val httpClient: HttpClient
) {
    suspend fun authenticate(): AuthResponse {
        val authString = "Bearer ${AppConfig.clientSecret}"

        val response: HttpResponse = httpClient.post("${AppConfig.gigachatAuthBaseUrl}/oauth") {
            contentType(ContentType.Application.FormUrlEncoded)
            header("Authorization", authString)
            header("RqUID", generateUUID())
            setBody("scope=${AppConfig.gigaChatAuthScope}")
        }

        return response.body()
    }
}