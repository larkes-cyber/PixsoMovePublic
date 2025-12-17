package com.larkes.pixsomove.feature.designsystem

import com.larkes.pixsomove.feature.designsystem.model.ComponentDefinition
import com.larkes.pixsomove.feature.designsystem.model.ComponentParameter

object DesignSystemProvider {

    val components: List<ComponentDefinition> = listOf(
        ComponentDefinition(
            name = "CellBase",
            `package` = "ru.sber.nova.composecore.cell.base",
            pixsoName = "Cell - 01 Сell Base",
            parameters = listOf(
                ComponentParameter(
                    name = "titleText",
                    type = "ru.sber.nova.composecore.utils.segment.Text",
                    hasDefault = false,
                    nullable = false,
                    kdocDescription = "текст заголовка"
                ),
                ComponentParameter(
                    name = "modifier",
                    type = "androidx.compose.ui.Modifier",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "модифаер для позиционирования"
                ),
                ComponentParameter(
                    name = "titleMaxLines",
                    type = "kotlin.Int",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "максимальное количество строк в заголовке, по дефолту = 2"
                ),
                ComponentParameter(
                    name = "subtitleText",
                    type = "ru.sber.nova.composecore.utils.segment.Text",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "текст подзаголовка, по дефолту пустая строка"
                ),
                ComponentParameter(
                    name = "subtitleMaxLines",
                    type = "kotlin.Int",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "максимальное количество строк в подзаголовке, по дефолту = 2"
                ),
                ComponentParameter(
                    name = "isSubtitleVisible",
                    type = "kotlin.Boolean",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "видимость подзаголовка, по дефолту не видим"
                ),
                ComponentParameter(
                    name = "statusText",
                    type = "ru.sber.nova.composecore.utils.segment.Text",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "текст статуса, по дефолту пустая строка"
                ),
                ComponentParameter(
                    name = "statusMaxLines",
                    type = "kotlin.Int",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "максимальное количество строк в статусе, по дефолту = 2"
                ),
                ComponentParameter(
                    name = "isStatusVisible",
                    type = "kotlin.Boolean",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "видимость статуса, по дефолту не видим"
                ),
                ComponentParameter(
                    name = "image",
                    type = "ru.sber.nova.composecore.utils.segment.Imageable",
                    hasDefault = true,
                    nullable = true,
                    kdocDescription = "икнока"
                ),
                ComponentParameter(
                    name = "isIconVisible",
                    type = "kotlin.Boolean",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "видимость иконки"
                ),
                ComponentParameter(
                    name = "isDividerVisible",
                    type = "kotlin.Boolean",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "видимость дивайдера"
                ),
                ComponentParameter(
                    name = "isEnabled",
                    type = "kotlin.Boolean",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "доступность филда"
                ),
                ComponentParameter(
                    name = "onClick",
                    type = "kotlin.Function0",
                    hasDefault = true,
                    nullable = true,
                    kdocDescription = "клик-лиснер"
                ),
                ComponentParameter(
                    name = "shimmerType",
                    type = "ru.sber.nova.composecore.shimmer.ShimmerType",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "[ShimmerType]"
                ),
                ComponentParameter(
                    name = "isChevronVisible",
                    type = "kotlin.Boolean",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "видимость шеврона"
                )
            )
        ),
        ComponentDefinition(
            name = "SectionHeaderBase",
            `package` = "ru.sber.nova.composecore.sectionheader.base",
            pixsoName = "SectionHeader - 01 Base",
            parameters = listOf(
                ComponentParameter(
                    name = "titleText",
                    type = "ru.sber.nova.composecore.utils.segment.Text",
                    hasDefault = false,
                    nullable = false,
                    kdocDescription = "текст заголовка"
                ),
                ComponentParameter(
                    name = "modifier",
                    type = "androidx.compose.ui.Modifier",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "модифаер для позиционирования"
                ),
                ComponentParameter(
                    name = "titleMaxLines",
                    type = "kotlin.Int",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "максимальное количество строк в заголовке"
                ),
                ComponentParameter(
                    name = "subtitleText",
                    type = "ru.sber.nova.composecore.utils.segment.Text",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "текст подзаголовка"
                ),
                ComponentParameter(
                    name = "isSubtitleVisible",
                    type = "kotlin.Boolean",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "видимость подзаголовка"
                ),
                ComponentParameter(
                    name = "subtitleMaxLines",
                    type = "kotlin.Int",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "максимальное количество строк в сабтайтле"
                ),
                ComponentParameter(
                    name = "style",
                    type = "ru.sber.nova.composecore.sectionheader.base.SectionHeaderBaseStyle",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "вид хедера, см подробнее [SectionHeaderBaseStyle]"
                ),
                ComponentParameter(
                    name = "shimmerType",
                    type = "ru.sber.nova.composecore.shimmer.ShimmerType",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "[ShimmerType]"
                )
            )
        ),
        ComponentDefinition(
            name = "AppBarBase",
            `package` = "ru.sber.nova.composecore.appbar.base",
            pixsoName = "AppBar - 01 Base",
            parameters = listOf(
                ComponentParameter(
                    name = "onNavigationClick",
                    type = "kotlin.Function0",
                    hasDefault = false,
                    nullable = false,
                    kdocDescription = "обработчик события навигации"
                ),
                ComponentParameter(
                    name = "style",
                    type = "ru.sber.nova.composecore.appbar.AppBarStyleType",
                    hasDefault = false,
                    nullable = false,
                    kdocDescription = "[AppBarStyleType]"
                ),
                ComponentParameter(
                    name = "modifier",
                    type = "androidx.compose.ui.Modifier",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "[Modifier]"
                ),
                ComponentParameter(
                    name = "navIcon",
                    type = "ru.sber.nova.composecore.appbar.AppBarNavigationIcon",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "тип кнопки навигации"
                ),
                ComponentParameter(
                    name = "title",
                    type = "ru.sber.nova.composecore.utils.segment.Textable",
                    hasDefault = true,
                    nullable = true,
                    kdocDescription = "основной тескт"
                ),
                ComponentParameter(
                    name = "subtitle",
                    type = "ru.sber.nova.composecore.utils.segment.Textable",
                    hasDefault = true,
                    nullable = true,
                    kdocDescription = "подтекст"
                ),
                ComponentParameter(
                    name = "titleAnimation",
                    type = "ru.sber.nova.composecore.appbar.base.TitleAnimation",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "анимация которую нужно проиграть при смене заголовка"
                ),
                ComponentParameter(
                    name = "avatarImage",
                    type = "ru.sber.nova.composecore.utils.segment.Image",
                    hasDefault = true,
                    nullable = true,
                    kdocDescription = "икнока аватара"
                ),
                ComponentParameter(
                    name = "avatarText",
                    type = "ru.sber.nova.composecore.utils.segment.Text",
                    hasDefault = true,
                    nullable = true,
                    kdocDescription = "две буквы на аватаре"
                ),
                ComponentParameter(
                    name = "isAvatarVisible",
                    type = "kotlin.Boolean",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "видимость аватара"
                ),
                ComponentParameter(
                    name = "avatarOnClick",
                    type = "kotlin.Function0",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "действие при клике на аватар"
                ),
                ComponentParameter(
                    name = "actions",
                    type = "kotlinx.collections.immutable.ImmutableSet",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "элементы меню"
                ),
                ComponentParameter(
                    name = "onActionsItemClick",
                    type = "kotlin.Function1",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "действие при клике на actions"
                ),
                ComponentParameter(
                    name = "shimmerType",
                    type = "ru.sber.nova.composecore.shimmer.ShimmerType",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "тип шиммера"
                ),
                ComponentParameter(
                    name = "scrollBehavior",
                    type = "androidx.compose.material3.TopAppBarScrollBehavior",
                    hasDefault = true,
                    nullable = true,
                    kdocDescription = "поведение аппбара при скролле"
                ),
                ComponentParameter(
                    name = "isNeedElevation",
                    type = "kotlin.Boolean",
                    hasDefault = true,
                    nullable = false,
                    kdocDescription = "нужна ли тень дивайдер. Зависит от [scrollBehavior], если он null - статична"
                )
            )
        )
    )

    fun getComponentByName(name: String): ComponentDefinition? {
        return components.find { it.name == name }
    }

    fun getComponentByPixsoName(pixsoName: String): ComponentDefinition? {
        return components.find { it.pixsoName == pixsoName }
    }
}
