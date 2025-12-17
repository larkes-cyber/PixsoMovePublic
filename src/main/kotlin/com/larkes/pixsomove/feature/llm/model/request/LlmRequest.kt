package com.larkes.pixsomove.feature.llm.model.request

import com.larkes.pixsomove.feature.llm.model.LlmMessage
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LlmRequest(
    @SerialName("model") val model: String,
    @SerialName("messages") val messages: List<LlmMessage>,
    @SerialName("temperature") val temperature: Double = 0.7,
    @SerialName("max_tokens") val maxTokens: Int? = null,
    @SerialName("stream") val stream: Boolean = false
)