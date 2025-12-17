package com.example.models

import com.larkes.pixsomove.feature.designsystem.model.ComponentDefinition
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PixsoNodeRequest(
    val projectName: String? = null,
    val pageName: String? = null,
    val pageId: String? = null,
    val timestamp: String = "",
    val nodes: List<SerializedNode> = emptyList(),
    val visualGraph: List<VisualNodeDTO>? = null
)
@Serializable
data class VisualNodeDTO(
    @SerialName("id")
    val id: String? = null,

    @SerialName("n")
    val name: String? = null,

    @SerialName("t")
    val type: String? = null,

    @SerialName("d")
    val depth: Int = 0,

    @SerialName("c")
    val children: List<VisualNodeDTO>? = null
)

@Serializable
data class ShortSerializedNode(
    val id: String? = null,
    val name: String? = null,
    val type: String? = null,
    val visible: Boolean? = null,
    val x: Double? = null,
    val y: Double? = null,
    val width: Double? = null,
    val height: Double? = null,
    val children: List<ShortSerializedNode>? = null,
    val cornerRadius: Double? = null,
    val layoutMode: String? = null,
    val padding: Padding? = null,
    val itemSpacing: Double? = null,
    val constraints: NodeConstraints? = null,
    val mainComponent: MainComponent? = null,
    val dsComponentDescription: ComponentDefinition? = null,
    val text: NodeText? = null
)

@Serializable
data class SerializedNode(
    val id: String? = null,
    val name: String? = null,
    val type: String? = null,
    val visible: Boolean? = null,
    val locked: Boolean? = null,
    val x: Double? = null,
    val y: Double? = null,
    val width: Double? = null,
    val height: Double? = null,
    val opacity: Double? = null,
    val previewImage: String? = null,
    val children: List<SerializedNode>? = null,
    val text: NodeText? = null,
    val fills: List<NodeFill>? = null,
    val strokes: List<NodeStroke>? = null,
    val effects: List<NodeEffect>? = null,
    val cornerRadius: Double? = null,
    val layoutMode: String? = null,
    val absoluteBoundingBox: BoundingBox? = null,
    val absoluteTransform: List<List<Double>>? = null,
    val relativeTransform: List<List<Double>>? = null,
    val childrenCount: Int? = null,
    val blendMode: String? = null,
    val isMask: Boolean? = null,
    val layoutAlign: String? = null,
    val layoutGrow: Int? = null,
    val padding: Padding? = null,
    val itemSpacing: Double? = null,
    val constraints: NodeConstraints? = null,
    val prototypeStartNodeId: String? = null,
    val pluginData: Map<String, String>? = null,
    val sharedPluginData: Map<String, String>? = null,
    val booleanOperation: String? = null,
    val vector: NodeVector? = null,
    val image: NodeImage? = null,
    val fillStyleId: String? = null,
    val strokeStyleId: String? = null,
    val effectStyleId: String? = null,
    val exportSettings: List<String>? = null,
    val transformStyle: String? = null,
    val layoutGrids: List<LayoutGrid>? = null,
    val rotation: Double? = null,
    val mainComponent: MainComponent? = null
)

@Serializable
data class NodeText(
    val characters: String? = null,
    val style: TextStyle? = null,
    val textTransforms: List<String>? = null,
    val characterStyleOverrides: List<Int>? = null
)

@Serializable
data class TextStyle(
    val fontFamily: String? = null,
    val fontSize: Double? = null,
    val fontWeight: Int? = null,
    val fontStyle: String? = null,
    val lineHeight: Double? = null,
    val letterSpacing: Double? = null,
    val textAlignHorizontal: String? = null,
    val textAlignVertical: String? = null,
    val paragraphSpacing: Double? = null,
    val textCase: String? = null,
    val textDecoration: String? = null
)

@Serializable
data class MainComponent(
    val id: String? = null,
    val name: String? = null,
    val key: String? = null,
    val description: String? = null
)

@Serializable
data class NodeFill(
    val type: String? = null,
    val visible: Boolean? = null,
    val blendMode: String? = null,
    val opacity: Double? = null,
    val color: Color? = null,
    val gradientStops: List<GradientStop>? = null,
    val gradientTransform: List<List<Double>>? = null,
    val imageRef: String? = null,
    val scaleMode: String? = null
)

@Serializable
data class Color(
    val r: Double? = null,
    val g: Double? = null,
    val b: Double? = null,
    val a: Double? = null
)

@Serializable
data class GradientStop(
    val position: Double? = null,
    val color: Color? = null
)

@Serializable
data class NodeStroke(
    val type: String? = null,
    val visible: Boolean? = null,
    val blendMode: String? = null,
    val opacity: Double? = null,
    val color: Color? = null,
    val strokeWeight: Double? = null,
    val strokeAlign: String? = null,
    val strokeCap: String? = null,
    val strokeJoin: String? = null
)

@Serializable
data class BoundingBox(
    val height: Double? = null,
    val width: Double? = null,
    val x: Double? = null,
    val y: Double? = null
)

@Serializable
data class Padding(
    val top: Double? = null,
    val right: Double? = null,
    val bottom: Double? = null,
    val left: Double? = null
)

@Serializable
data class NodeConstraints(
    val horizontal: String? = null,
    val vertical: String? = null
)

@Serializable
data class NodeEffect(
    val type: String? = null,
    val visible: Boolean? = null,
    val radius: Double? = null,
    val color: Color? = null
)

@Serializable
data class NodeVector(
    val pathData: List<PathData>? = null,
    val windingRule: String? = null
)

@Serializable
data class PathData(
    val data: String? = null,
    @SerialName("windingRule")
    val pathWindingRule: String? = null
)

@Serializable
data class NodeImage(
    val imageRef: String? = null,
    val scaleMode: String? = null,
    val opacity: Double? = null
)

@Serializable
data class LayoutGrid(
    val pattern: String? = null,
    val visible: Boolean? = null,
    val color: Color? = null,
    val sectionSize: Double? = null,
    val alignment: String? = null,
    val gutterSize: Double? = null,
    val offset: Double? = null,
    val count: Int? = null
)