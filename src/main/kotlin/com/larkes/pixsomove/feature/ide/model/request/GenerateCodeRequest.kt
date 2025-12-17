package com.larkes.pixsomove.feature.ide.model.request

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GenerateCodeRequest(
    @SerialName("nodeId") val nodeId: String,
    @SerialName("prompt") val prompt: String?
)