package com.larkes.pixsomove.feature.admin.model

import kotlinx.serialization.Serializable

@Serializable
data class UpdateConfigRequest(
    val llmName: String,
    val llmBaseUrl: String,
    val clientSecret: String?,
    val gigaChatEnabled: Boolean
)
