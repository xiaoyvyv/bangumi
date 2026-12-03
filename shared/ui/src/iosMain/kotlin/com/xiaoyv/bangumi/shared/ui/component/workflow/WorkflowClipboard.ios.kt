package com.xiaoyv.bangumi.shared.ui.component.workflow

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.platform.ClipEntry

@OptIn(ExperimentalComposeUiApi::class)
internal actual fun ClipEntry.readWorkflowClipboardText(): String? = getPlainText()
