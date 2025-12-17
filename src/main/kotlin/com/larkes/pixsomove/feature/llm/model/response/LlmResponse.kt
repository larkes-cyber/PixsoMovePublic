package com.larkes.pixsomove.feature.llm.model.response

import com.larkes.pixsomove.feature.llm.model.LlmMessage
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LlmResponse(
    @SerialName("choices") val choices: List<LlmChoice>,
)

@Serializable
data class LlmChoice(
    @SerialName("message") val message: LlmMessage
)