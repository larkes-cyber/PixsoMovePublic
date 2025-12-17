package com.larkes.pixsomove.feature.ide.model.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PixsoPageResponse(
    @SerialName("id") val id: String,
    @SerialName("name") val name: String,
    @SerialName("projectName") val projectName: String,
)