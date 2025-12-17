package com.larkes.pixsomove.feature.ide.model.response

import kotlinx.serialization.Serializable

@Serializable
data class PixsoGridItemResponse(
    val id: String?,
    val title: String?,
    val image: String?
)