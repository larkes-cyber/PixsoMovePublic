package com.larkes.pixsomove.feature.llm

import com.larkes.pixsomove.config.AppConfig
import com.larkes.pixsomove.feature.llm.auth.LlmTokenProvider
import com.larkes.pixsomove.feature.llm.model.LlmMessage
import com.larkes.pixsomove.feature.llm.model.request.LlmRequest
import com.larkes.pixsomove.feature.llm.model.response.LlmResponse
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.http.*

class LlmClient(
    private val httpClient: HttpClient,
    private val tokenProvider: LlmTokenProvider,
    private val systemPromptProvider: SystemPromptProvider
) {

    suspend fun handleMessage(
        prompt: String
    ): String {
        val request = LlmRequest(
            model = AppConfig.llmName,
            messages = listOf(
                LlmMessage(
                    "system", systemPromptProvider.getSystemPrompt()
                ),
                LlmMessage(
                    "user", prompt
                )
            )
        )

        return httpClient.post("${AppConfig.llmBaseUrl}/chat/completions") {
            contentType(ContentType.Application.Json)
            header("Authorization", "Bearer ${tokenProvider.provideToken()}")
            setBody(request)
        }.body<LlmResponse>().choices.firstOrNull()?.message?.content.orEmpty()
    }
}