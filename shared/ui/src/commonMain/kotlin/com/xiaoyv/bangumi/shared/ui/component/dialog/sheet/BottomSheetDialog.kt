package com.xiaoyv.bangumi.shared.ui.component.dialog.sheet

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.statusBarsPadding
import com.xiaoyv.bangumi.shared.ui.components.BottomSheetDefaults
import com.xiaoyv.bangumi.shared.ui.components.ModalBottomSheet
import com.xiaoyv.bangumi.shared.ui.components.ModalBottomSheetProperties
import com.xiaoyv.bangumi.shared.ui.components.SheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.Modifier.Companion
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.xiaoyv.bangumi.shared.ui.components.contentColorFor


@Composable
fun BottomSheetDialog(
    modifier: Modifier = Modifier,
    state: BottomSheetDialogState = rememberSheetDialogState(),
    sheetMaxWidth: Dp = BottomSheetDefaults.SheetMaxWidth,
    shape: Shape = BottomSheetDefaults.ExpandedShape,
    containerColor: Color = BottomSheetDefaults.ContainerColor,
    contentColor: Color = contentColorFor(containerColor),
    tonalElevation: Dp = 0.dp,
    scrimColor: Color = BottomSheetDefaults.ScrimColor,
    sheetGesturesEnabled: Boolean = true,
    dragHandle: @Composable (() -> Unit)? = { BottomSheetDefaults.DragHandle() },
    contentWindowInsets: @Composable () -> WindowInsets = { BottomSheetDefaults.modalWindowInsets },
    content: @Composable ColumnScope.() -> Unit,
) {
    if (state.showing) {
        ModalBottomSheet(
            modifier = modifier.statusBarsPadding(),
            onDismissRequest = { state.dismiss() },
            sheetState = state.sheetState,
            sheetGesturesEnabled = sheetGesturesEnabled,
            sheetMaxWidth = sheetMaxWidth,
            shape = shape,
            containerColor = containerColor,
            contentColor = contentColor,
            tonalElevation = tonalElevation,
            scrimColor = scrimColor,
            dragHandle = dragHandle,
            contentWindowInsets = contentWindowInsets,
            properties = ModalBottomSheetProperties(state.cancelable),
            content = content
        )
    }
}
