package com.larkes.pixsomove.feature.designsystem.model

import kotlinx.serialization.Serializable

@Serializable
data class ComponentDefinition(
    val name: String,
    val `package`: String,
    val pixsoName: String,
    val parameters: List<ComponentParameter>
)

@Serializable
data class ComponentParameter(
    val name: String,
    val type: String,
    val hasDefault: Boolean,
    val nullable: Boolean,
    val kdocDescription: String
)