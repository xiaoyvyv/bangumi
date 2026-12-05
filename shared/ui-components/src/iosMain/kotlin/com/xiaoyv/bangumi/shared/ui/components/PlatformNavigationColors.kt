package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.material3.NavigationBarItemColors
import androidx.compose.material3.NavigationItemColors
import androidx.compose.material3.ShortNavigationBarItemDefaults
import androidx.compose.runtime.Composable

@Composable
internal actual fun navigationBarItemColors(colors: NavigationBarItemColors): NavigationItemColors =
    ShortNavigationBarItemDefaults.colors(
        selectedIconColor = colors.selectedIconColor,
        selectedTextColorTopIconPosition = colors.selectedTextColor,
        selectedTextColorStartIconPosition = colors.selectedTextColor,
        selectedIndicatorColor = colors.selectedIndicatorColor,
        unselectedIconColor = colors.unselectedIconColor,
        unselectedTextColor = colors.unselectedTextColor,
        disabledIconColor = colors.disabledIconColor,
        disabledTextColor = colors.disabledTextColor,
    )
