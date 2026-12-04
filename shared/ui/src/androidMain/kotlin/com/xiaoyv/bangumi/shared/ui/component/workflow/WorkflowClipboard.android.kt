package com.xiaoyv.bangumi.shared.ui.component.workflow

import androidx.compose.ui.platform.ClipEntry

internal actual fun ClipEntry.readWorkflowClipboardText(): String? =
    clipData.takeIf { it.itemCount > 0 }?.getItemAt(0)?.text?.toString()
