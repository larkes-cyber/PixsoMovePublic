package com.larkes.pixsomove.feature.ide.service

import com.example.models.SerializedNode
import com.example.models.ShortSerializedNode
import com.example.models.VisualNodeDTO
import com.larkes.pixsomove.db.DesignDatabase
import com.larkes.pixsomove.feature.designsystem.DesignSystemProvider
import com.larkes.pixsomove.feature.ide.model.response.PixsoGridItemResponse
import com.larkes.pixsomove.feature.ide.model.response.PixsoPageResponse
import com.larkes.pixsomove.feature.llm.LlmClient
import kotlinx.serialization.json.Json

class IdeService(
    private val llmClient: LlmClient
) {

    fun getPixsoPages(): List<PixsoPageResponse> {
        return DesignDatabase.database.entries.map {
            PixsoPageResponse(
                id = it.value.id,
                name = it.value.name,
                projectName = it.value.projectName
            )
        }
    }

    fun getGridItemChilds(projectId: String, nodeId: String): List<VisualNodeDTO> {
        val projectVisualNodes = DesignDatabase.database[projectId] ?: return emptyList()
        val visualNode = findNodeByIdInVisualNodes(projectVisualNodes.shortNodes, nodeId)
        return visualNode?.children ?: emptyList()
    }

    fun getPixsoGrid(projectId: String): List<PixsoGridItemResponse> {
        val framesIds = DesignDatabase
            .database[projectId]
            ?.shortNodes?.filter { it.type == "FRAME" }
            ?: return emptyList()
        val gripItems = framesIds.map {
            val node = findNodeById( DesignDatabase
                .database[projectId]?.fullNodes ?: listOf(), it.id ?: "")
            PixsoGridItemResponse(
                id = node?.id,
                title = node?.name,
                image = node?.previewImage
            )
        }
        return gripItems
    }

    fun getPageTree(pageId: String): List<VisualNodeDTO>? {
        return DesignDatabase.database[pageId]?.shortNodes
    }

    suspend fun generateCode(
        pageId: String,
        nodeId: String,
        prompt: String? = null
    ): String? {
        val design = DesignDatabase.database[pageId]?.fullNodes ?: return null
        val node = findNodeByIdShort(design, nodeId)
        val strNode = Json.encodeToString(node)

        val prompt = listOfNotNull(
            "Напиши код на jetpack compose для android по описанию компонента: $strNode",
            prompt
        ).joinToString(". ")
        val llmResponse = llmClient.handleMessage(prompt)

        return llmResponse
    }

    private fun findNodeById(nodes: List<SerializedNode>, targetId: String): SerializedNode? {
        for (node in nodes) {
            if (node.id == targetId) {
                return node
            }

            node.children?.let { children ->
                val foundInChildren = findNodeById(children, targetId)
                if (foundInChildren != null) {
                    return foundInChildren
                }
            }
        }

        return null
    }

    private fun findNodeByIdShort(nodes: List<SerializedNode>, targetId: String): ShortSerializedNode? {
        for (node in nodes) {
            if (node.id == targetId) {
                return node.toShort()
            }

            node.children?.let { children ->
                val foundInChildren = findNodeById(children, targetId)
                if (foundInChildren != null) {
                    return foundInChildren.toShort()
                }
            }
        }

        return null
    }

    private fun findNodeByIdInVisualNodes(nodes: List<VisualNodeDTO>, targetId: String): VisualNodeDTO? {
        for (node in nodes) {
            if (node.id == targetId) {
                return node
            }

            node.children?.let { children ->
                val foundInChildren = findNodeByIdInVisualNodes(children, targetId)
                if (foundInChildren != null) {
                    return foundInChildren
                }
            }
        }

        return null
    }

    private fun SerializedNode.toShort(): ShortSerializedNode {
        val dsComponent = mainComponent?.description?.let { description ->
            extractComposeValue(description)?.let { composeName ->
                DesignSystemProvider.getComponentByName(composeName)
            }
        }

        return ShortSerializedNode(
            id = id,
            name = name,
            type = type,
            visible = visible,
            x = x,
            y = y,
            width = width,
            height = height,
            children = children?.map { child: SerializedNode -> child.toShort() },
            cornerRadius = cornerRadius,
            layoutMode = layoutMode,
            padding = padding,
            itemSpacing = itemSpacing,
            constraints = constraints,
            mainComponent = mainComponent,
            dsComponentDescription = dsComponent,
            text = text
        )
    }

    private fun extractComposeValue(description: String): String? {
        return description
            .lines()
            .firstOrNull { it.trim().startsWith("Compose:", ignoreCase = true) }
            ?.substringAfter(":")
            ?.trim()
    }
}