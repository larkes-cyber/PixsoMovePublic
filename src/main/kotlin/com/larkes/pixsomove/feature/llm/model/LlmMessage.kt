package com.larkes.pixsomove.feature.llm.model

import kotlinx.serialization.Serializable

@Serializable
data class LlmMessage(
    val role: String,
    val content: String
)