package com.xiaoyv.bangumi.shared.ui.component.divider

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import com.xiaoyv.bangumi.shared.ui.components.DividerDefaults
import com.xiaoyv.bangumi.shared.ui.components.HorizontalDivider


@Composable
fun BgmHorizontalDivider(
    modifier: Modifier = Modifier,
    thickness: Dp = DividerDefaults.currentThickness,
    color: Color = DividerDefaults.color,
) {
    HorizontalDivider(modifier, thickness, color)
}
