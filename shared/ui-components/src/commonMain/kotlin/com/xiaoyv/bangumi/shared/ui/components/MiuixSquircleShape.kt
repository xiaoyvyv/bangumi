package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.squircle.addSquircleRect
import top.yukonga.miuix.kmp.squircle.isSquircleEnabled

/**
 * 创建与当前平台 Miuix 圆角能力一致的形状。
 *
 * @param cornerRadius 圆角半径。
 * @return 平滑圆角可用时使用平滑轮廓，否则使用普通圆角。
 */
@Composable
internal fun rememberMiuixSquircleShape(cornerRadius: Dp): Shape {
    val squircleEnabled = isSquircleEnabled()
    return remember(cornerRadius, squircleEnabled) {
        MiuixSquircleShape(cornerRadius, squircleEnabled, roundBottomCorners = true)
    }
}

/**
 * 创建仅顶部带平滑圆角的 Miuix 形状。
 *
 * @param cornerRadius 顶部圆角半径。
 * @return 平台支持平滑圆角时使用平滑轮廓，否则使用普通圆角。
 */
@Composable
internal fun rememberMiuixTopSquircleShape(cornerRadius: Dp): Shape {
    val squircleEnabled = isSquircleEnabled()
    return remember(cornerRadius, squircleEnabled) {
        MiuixSquircleShape(cornerRadius, squircleEnabled, roundBottomCorners = false)
    }
}

@Immutable
private data class MiuixSquircleShape(
    val cornerRadius: Dp,
    val squircleEnabled: Boolean,
    val roundBottomCorners: Boolean,
) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density,
    ): Outline {
        if (!squircleEnabled) {
            val bottomRadius = if (roundBottomCorners) cornerRadius else 0.dp
            return RoundedCornerShape(
                topStart = cornerRadius,
                topEnd = cornerRadius,
                bottomEnd = bottomRadius,
                bottomStart = bottomRadius,
            ).createOutline(size, layoutDirection, density)
        }
        val radius = with(density) { cornerRadius.toPx() }
        val bottomRadius = if (roundBottomCorners) radius else 0f
        val path = Path().apply {
            addSquircleRect(
                width = size.width,
                height = size.height,
                topLeft = radius,
                topRight = radius,
                bottomRight = bottomRadius,
                bottomLeft = bottomRadius,
            )
        }
        return Outline.Generic(path)
    }
}
