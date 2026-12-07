package com.xiaoyv.bangumi.shared.ui.component.bar

import androidx.annotation.FloatRange
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.xiaoyv.bangumi.core_resource.resources.Res
import com.xiaoyv.bangumi.core_resource.resources.ic_action_star
import com.xiaoyv.bangumi.core_resource.resources.ic_action_star_border
import com.xiaoyv.bangumi.core_resource.resources.ic_action_star_half
import com.xiaoyv.bangumi.shared.ui.component.text.StarColor
import org.jetbrains.compose.resources.vectorResource
import kotlin.math.roundToInt

private class HalfCutoutShape(private val ratio: Float) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density,
    ): Outline {
        return Outline.Rectangle(Rect(Offset.Zero, Size((size.width * ratio), size.height)))
    }
}

@Composable
fun RatingBar(
    @FloatRange(from = 0.0, to = 10.0) value: Double,
    modifier: Modifier = Modifier,
    activeColor: Color = Color(0xFFFFAA00),
    inactiveColor: Color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
    starSize: Dp = 24.dp,
) {
    val fiveScaleValue = value / 2

    Row(modifier = modifier) {
        for (i in 1..5) {
            val starValue = i.toDouble()
            val fillRatio = when {
                fiveScaleValue >= starValue -> 1.0f
                fiveScaleValue > starValue - 1 -> (fiveScaleValue - (starValue - 1)).toFloat()
                else -> 0.0f
            }

            Box(
                modifier = Modifier.size(starSize),
                contentAlignment = Alignment.Center
            ) {
                // 底层灰色星（未激活部分）
                Icon(
                    imageVector = vectorResource(Res.drawable.ic_action_star),
                    contentDescription = null,
                    tint = inactiveColor,
                    modifier = Modifier.size(starSize)
                )

                // 上层彩色心（激活部分）
                if (fillRatio > 0f) {
                    Icon(
                        imageVector = vectorResource(Res.drawable.ic_action_star),
                        contentDescription = null,
                        tint = activeColor,
                        modifier = Modifier.size(starSize).run {
                            if (fillRatio == 1f) this else clip(HalfCutoutShape(fillRatio))
                        },
                    )
                }
            }
        }
    }
}

@Composable
fun RatingSeekBar(
    rating: Int,
    onRatingChanged: (Int) -> Unit,
    modifier: Modifier = Modifier,
    stars: Int = 5,
    starSize: Dp = 24.dp,
    horizontalArrangement: Arrangement.Horizontal = Arrangement.Center,
    verticalAlignment: Alignment.Vertical = Alignment.CenterVertically,
) {
    Row(
        modifier = modifier
            .wrapContentWidth()
            .pointerInput(onRatingChanged) {
                detectHorizontalDragGestures { change, _ ->
                    val x = change.position.x.coerceIn(0f, size.width.toFloat())
                    val widthPerStar = size.width / stars
                    // 每个星分 2 分，从0开始
                    val newRating = ((x / widthPerStar) * 2).roundToInt().coerceIn(0, stars * 2)
                    onRatingChanged(newRating)
                }
            },
        horizontalArrangement = horizontalArrangement,
        verticalAlignment = verticalAlignment
    ) {
        for (i in 1..stars) {
            val icon = when {
                i * 2 <= rating -> vectorResource(Res.drawable.ic_action_star)
                i * 2 - 1 == rating -> vectorResource(Res.drawable.ic_action_star_half)
                else -> vectorResource(Res.drawable.ic_action_star_border)
            }
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier
                    .size(starSize)
                    .clip(CircleShape)
                    .clickable { onRatingChanged(i * 2) },
                tint = StarColor
            )
        }
    }
}
