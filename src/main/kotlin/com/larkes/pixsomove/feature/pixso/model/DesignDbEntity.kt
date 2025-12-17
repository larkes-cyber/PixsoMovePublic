package com.larkes.pixsomove.feature.pixso.model

import com.example.models.SerializedNode
import com.example.models.VisualNodeDTO

data class DesignDbEntity(
    val id: String,
    val name: String,
    val fullNodes: List<SerializedNode>,
    val shortNodes: List<VisualNodeDTO>,
    val projectName: String
)