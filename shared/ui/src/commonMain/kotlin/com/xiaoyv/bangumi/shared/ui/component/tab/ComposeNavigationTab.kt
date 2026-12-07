package com.xiaoyv.bangumi.shared.ui.component.tab

import androidx.compose.runtime.Immutable
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.StringResource

@Immutable
data class ComposeNavigationTab(
    val type: String,
    val label: StringResource,
    val icon: DrawableResource,
)
