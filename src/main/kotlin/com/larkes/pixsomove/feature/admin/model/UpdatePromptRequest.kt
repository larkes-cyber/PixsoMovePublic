package com.larkes.pixsomove.feature.admin.model

import kotlinx.serialization.Serializable

@Serializable
data class UpdatePromptRequest(
    val prompt: String
)
